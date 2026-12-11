package com.accenture.test.franchise.Domain.Entities;

public record Branch(
    Long id, 
    Long franchiseId, 
    String name
) {
}
