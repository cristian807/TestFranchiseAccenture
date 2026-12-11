package com.accenture.test.franchise.Infrastructure.Persistence.Entity;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;


@Data
@AllArgsConstructor
@Table(name = "franchises")
@NoArgsConstructor
public class FranchiseEntity {
    @Id
    @Column("franchise_id")
    private Long id;

    @Column("name")
    private String name;
}
