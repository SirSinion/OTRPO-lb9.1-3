package com.company.lb9.view.touristroute;

import com.company.lb9.entity.TouristRoute;
import com.company.lb9.service.TourismStatisticsService;
import com.company.lb9.view.main.MainView;
import com.vaadin.flow.component.ClickEvent;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.Notifications;
import io.jmix.flowui.component.textfield.TypedTextField;
import io.jmix.flowui.kit.component.button.JmixButton;
import io.jmix.flowui.view.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.stream.Collectors;

@Route(value = "tourist-routes", layout = MainView.class)
@ViewController(id = "TouristRoute.list")
@ViewDescriptor(path = "tourist-route-list-view.xml")
@LookupComponent("touristRoutesDataGrid")
@DialogMode(width = "64em")
public class TouristRouteListView extends StandardListView<TouristRoute> {

    @ViewComponent
    private TypedTextField<Double> minDistanceField;
    @ViewComponent
    private MessageBundle messageBundle;

    @Autowired
    private TourismStatisticsService tourismStatisticsService;
    @Autowired
    private Notifications notifications;

    @Subscribe(id = "findByMinDistanceButton", subject = "clickListener")
    public void onFindByMinDistanceButtonClick(final ClickEvent<JmixButton> event) {
        Double minDistance = minDistanceField.getTypedValue();
        if (minDistance == null) {
            notifications.create(messageBundle.getMessage("enterMinDistanceFirst")).show();
            return;
        }

        List<TouristRoute> routes = tourismStatisticsService.getRoutesWithDistanceAtLeast(minDistance);
        if (routes.isEmpty()) {
            notifications.create(messageBundle.formatMessage("findByMinDistanceResultEmpty", minDistance)).show();
            return;
        }

        String numbers = routes.stream()
                .map(r -> String.valueOf(r.getRouteNumber()))
                .collect(Collectors.joining(", "));
        notifications.create(messageBundle.formatMessage("findByMinDistanceResult", routes.size(), minDistance, numbers))
                .show();
    }
}
