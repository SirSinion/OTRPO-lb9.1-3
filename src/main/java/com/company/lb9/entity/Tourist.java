package com.company.lb9.entity;

import io.jmix.core.entity.annotation.JmixGeneratedValue;
import io.jmix.core.metamodel.annotation.InstanceName;
import io.jmix.core.metamodel.annotation.JmixEntity;
import jakarta.persistence.*;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@JmixEntity
@Table(name = "TOURIST")
@Entity
public class Tourist {

    @JmixGeneratedValue
    @Id
    @Column(name = "ID", nullable = false)
    private UUID id;

    @Version
    @Column(name = "VERSION", nullable = false)
    private Integer version;

    // ФИО
    @InstanceName
    @NotNull
    @Column(name = "FULL_NAME", nullable = false)
    private String fullName;

    // дата рождения
    @NotNull
    @Column(name = "BIRTH_DATE", nullable = false)
    private LocalDate birthDate;

    // количество ранее посещённых маршрутов
    @NotNull
    @Column(name = "VISITED_ROUTE_COUNT", nullable = false)
    private Integer visitedRouteCount;

    // база отдыха (many-to-one)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "RECREATION_BASE_ID")
    private RecreationBase recreationBase;

    // список туристических маршрутов (many-to-many, ведущая сторона)
    @ManyToMany
    @JoinTable(
            name = "TOURIST_ROUTE_LINK",
            joinColumns = @JoinColumn(name = "TOURIST_ID"),
            inverseJoinColumns = @JoinColumn(name = "ROUTE_ID")
    )
    private List<TouristRoute> routes;

    // геттеры/сеттеры

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public Integer getVersion() {
        return version;
    }

    public void setVersion(Integer version) {
        this.version = version;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public Integer getVisitedRouteCount() {
        return visitedRouteCount;
    }

    public void setVisitedRouteCount(Integer visitedRouteCount) {
        this.visitedRouteCount = visitedRouteCount;
    }

    public RecreationBase getRecreationBase() {
        return recreationBase;
    }

    public void setRecreationBase(RecreationBase recreationBase) {
        this.recreationBase = recreationBase;
    }

    public List<TouristRoute> getRoutes() {
        return routes;
    }

    public void setRoutes(List<TouristRoute> routes) {
        this.routes = routes;
    }
}