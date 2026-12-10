package sh.berman.pigeon.delivery;

import sh.berman.pigeon.messaging.MessageEntity;
import sh.berman.pigeon.routing.Destination;

public interface MessageHandler {
    DeliveryResult send (Destination destination, MessageEntity message);
}
