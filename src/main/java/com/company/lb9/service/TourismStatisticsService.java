package com.company.lb9.service;

import com.company.lb9.entity.RecreationBase;
import com.company.lb9.entity.Tourist;
import com.company.lb9.entity.TouristRoute;
import io.jmix.core.DataManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component("lb9_TourismStatisticsService")
public class TourismStatisticsService {

    @Autowired
    private DataManager dataManager;

    /**
     * 1.1 Aggregation via JPQL query: average distance of routes belonging to the given recreation base.
     */
    public Double getAverageRouteDistance(UUID recreationBaseId) {
        return dataManager.loadValue(
                        "select avg(e.distanceKm) from TouristRoute e where e.recreationBase.id = :baseId",
                        Double.class)
                .parameter("baseId", recreationBaseId)
                .one();
    }

    /**
     * 1.2 Aggregation performed explicitly in Java (Stream API) over a list loaded via DataManager:
     * total number of previously visited routes among tourists of the given recreation base.
     */
    public long getTotalVisitedRouteCount(UUID recreationBaseId) {
        List<Tourist> tourists = dataManager.load(Tourist.class)
                .query("select e from Tourist e where e.recreationBase.id = :baseId")
                .parameter("baseId", recreationBaseId)
                .list();

        return tourists.stream()
                .mapToLong(Tourist::getVisitedRouteCount)
                .sum();
    }

    /**
     * 1.3 Loading an entity by identifier.
     */
    public RecreationBase getRecreationBaseById(UUID id) {
        return dataManager.load(RecreationBase.class)
                .id(id)
                .one();
    }

    /**
     * 1.4 Loading a list of entities by condition via JPQL query with a named parameter.
     */
    public List<TouristRoute> getRoutesWithDistanceAtLeast(Double minDistanceKm) {
        return dataManager.load(TouristRoute.class)
                .query("select e from TouristRoute e where e.distanceKm >= :minDistance order by e.distanceKm")
                .parameter("minDistance", minDistanceKm)
                .list();
    }
}
