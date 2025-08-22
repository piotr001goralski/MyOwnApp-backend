package kurs.programowania.webaplikacji.myownappbackend.models.records;

import jakarta.validation.constraints.NotNull;

public record UpdateProductRequest(
    @NotNull Boolean forSale
) {}
