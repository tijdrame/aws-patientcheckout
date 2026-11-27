package com.emard.aws.lambda.s3sns;

public record PatientCheckoutEvent(
        String firstName,
        String middleName,
        String lastName,
        String ssn
) {
}
