package sh.berman.pigeon.routing;

import java.util.UUID;

public interface DestinationResolver {
    Destination resolve (UUID destinationId);
}
