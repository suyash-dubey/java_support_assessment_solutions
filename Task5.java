import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;

public class DocumentValidator {

    private static final Logger logger = LoggerFactory.getLogger(DocumentValidator.class);

    public ValidationResult validate(Document doc) {
        try {
            if (doc == null) {
                throw new RuntimeException("Document is null");
            }

            String content = doc.extractContent();

            if (content.isEmpty()) {
                throw new RuntimeException("Empty content");
            }

            return runValidationRules(content);

        } catch (Exception e) {
            // FIX 1: Replaced e.printStackTrace() with SLF4J logger.
            // Expected validation failures (known messages) are logged at WARN level
            // without a stack trace, so logs are not flooded with noise.
            // Unexpected errors are logged at ERROR level with full stack trace.
            if ("Document is null".equals(e.getMessage()) || "Empty content".equals(e.getMessage())) {
                logger.warn("Validation failed (expected): {}", e.getMessage());
            } else {
                logger.error("Unexpected error during validation", e);
            }

            // FIX 2: Return a meaningful ValidationResult(false) instead of null,
            // so callers always receive a non-null object and cannot NullPointerException.
            return new ValidationResult(false);
        }
    }

    public void validateBatch(List<Document> docs) {
        for (Document doc : docs) {
            try {
                ValidationResult r = validate(doc);

                // FIX 3: Added null guard before calling r.isValid() to prevent
                // NullPointerException in case validate() ever returns null.
                if (r != null && r.isValid()) { // issue 3
                    saveResult(r);
                }

            } catch (Exception e) {
                // silent — swallowed completely // issue 4

                // FIX 4: Replaced silent empty catch with SLF4J error log so batch
                // failures are visible and diagnosable without crashing the loop.
                logger.error("Unexpected error while processing document in batch", e);
            }
        }
    }
}
