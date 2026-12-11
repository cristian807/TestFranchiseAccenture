package com.accenture.test.franchise.Infrastructure.Persistence.Entity;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;


@Data
@Table(name = "branches")
@AllArgsConstructor
@NoArgsConstructor
public class BranchEntity {
    @Id
    @Column("branch_id")
    private Long id;

    @Column("franchise_id")
    private Long franchiseId;

    @Column("name")
    private String name;
}
