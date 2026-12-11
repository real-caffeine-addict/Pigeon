package sh.berman.pigeon.delivery;


import org.springframework.stereotype.Component;
import sh.berman.pigeon.security.EncryptionService;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.UUID;

@Component
public class TelegramBotHandler implements MessageHandler{
    private final HttpClient client;
    private final ObjectMapper mapper;
    private final EncryptionService encryptionService;
    private final static String TELEGRAM_BASE = "https://api.telegram.org/bot";

    private record SendMessageBody(String chat_id, String text){}
    public TelegramBotHandler (HttpClient client,
                               ObjectMapper mapper,
                               EncryptionService encryptionService) {
        this.client = client;
        this.mapper = mapper;
        this.encryptionService = new TokenEncryptionService();
    }

    @Override
    public DeliveryResult send(DeliveryEnvelope envelope) {
        String token = encryptionService.decrypt(
                getEncryptedTelegramToken(envelope.egressAgent())
        );
        String chatId = envelope.destination().address();
        String messageContent = envelope.message().getText();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(TELEGRAM_BASE + token + "/sendMessage"))
                .header("Content-Type", "application/json") //TODO: decide policy
                .POST(HttpRequest.BodyPublishers.ofString(
                        mapper.writeValueAsString(new SendMessageBody(chatId, messageContent))
                ))
                .build();
        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            return response.statusCode() >= 200 && response.statusCode() < 300 //TODO: improve mechanism
                    ? DeliveryResult.SUCCESS
                    : DeliveryResult.FAILURE;
        } catch (IOException | InterruptedException e) {
            return null;
        }
    }

    private String getEncryptedTelegramToken(UUID id) {
        return "Not implemented yet";
    }
}
