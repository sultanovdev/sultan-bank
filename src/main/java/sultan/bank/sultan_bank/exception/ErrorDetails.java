package sultan.bank.sultan_bank.exception;

import java.awt.*;
import java.time.LocalDateTime;

public record ErrorDetails(
        LocalDateTime timestamp,
        String message,
        String details,
        String errorCode

) {
}
