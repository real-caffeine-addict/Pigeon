package sh.berman.pigeon.delivery;

import sh.berman.pigeon.messaging.MessageEntity;
import sh.berman.pigeon.routing.Destination;

import java.util.UUID;

public record DeliveryEnvelope (
        UUID origin,
        Destination destination,
        UUID egressAgent,
        MessageEntity message
){}
