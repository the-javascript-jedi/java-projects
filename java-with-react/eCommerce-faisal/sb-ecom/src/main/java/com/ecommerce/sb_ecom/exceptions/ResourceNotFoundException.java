package com.ecommerce.sb_ecom.exceptions;

/**
 * Custom exception thrown when a record we look up (e.g. a Category by id) doesn't exist.
 * <p>
 * It extends RuntimeException, so it is "unchecked": we can throw it anywhere without
 * declaring "throws" on the method. (Like class NotFoundError extends Error in JS.)
 * <p>
 * It knows nothing about HTTP. MyGlobalExceptionHandler catches it and turns it into a 404.
 */
public class ResourceNotFoundException extends RuntimeException{
    // What kind of thing was not found, e.g. "Category"
    String resourceName;
    // Which field we searched by, e.g. "categoryId"
    String field;
    // The value we searched for, e.g. "5" (really the field's VALUE, despite the name)
    String fieldName;
    // Not used yet. Meant for a numeric id if we add a constructor that takes a Long.
    Long fieldId;

    /**
     * Usage: throw new ResourceNotFoundException("Category", "categoryId", "5");
     * Message produced: "Category not found with categoryId: 5"
     */
    public ResourceNotFoundException(String resourceName, String field, String fieldName) {
        // super(...) passes the message up to RuntimeException, which stores it.
        // That stored text is what e.getMessage() returns in the exception handler.
        super(String.format("%s not found with %s: %s",resourceName,field,fieldName));
        // Keep the individual pieces too, in case we want them later (e.g. in a JSON response).
        this.resourceName = resourceName;
        this.field = field;
        this.fieldName = fieldName;
    }

    // No-arg constructor: creates the exception with a null message.
    // Calling this means e.getMessage() returns null, so the 404 body would be empty.
    public ResourceNotFoundException() {
    }
}
