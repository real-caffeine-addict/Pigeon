package sh.berman.pigeon.routing;

import java.util.UUID;

public record Destination(
        UUID id,
        Channel channel,
        String address

) {
}
