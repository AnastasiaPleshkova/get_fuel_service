package ru.pleshkova.business.model.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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
@Table(name = "car_model")
public class CarModel extends BaseEntity {

    private String ruName;
    private String engName;
    private String gitId;

    @ManyToOne
    @JoinColumn(name = "car_maker_id")
    private CarMaker maker;
}
