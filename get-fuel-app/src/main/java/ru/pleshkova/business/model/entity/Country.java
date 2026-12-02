package ru.pleshkova.business.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "country")
public class Country extends BaseEntity {

    private String name;
    private String fullName;
    private String engName;
    @Column(name = "alfa_2")
    private String alfa2;
    @Column(name = "alfa_3")
    private String alfa3;
    private String iso;

}
