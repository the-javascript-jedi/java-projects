package com.ecommerce.sb_ecom.payload;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// Bundles a message and success flag into a consistent API response body.
@Data
@NoArgsConstructor
@AllArgsConstructor
public class APIResponse {
    // Describes the outcome, such as a success message or an error detail.
    public String message;

    // Indicates whether the operation succeeded.
    private boolean status;
}
