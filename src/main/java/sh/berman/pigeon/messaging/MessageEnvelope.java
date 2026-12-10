package sh.berman.pigeon.messaging;

import java.util.UUID;

public record MessageEnvelope(
        UUID origin,
        UUID destination,
        MessageEntity message
) {
}
