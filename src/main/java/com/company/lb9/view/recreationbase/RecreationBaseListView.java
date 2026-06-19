package com.company.lb9.view.recreationbase;

import com.company.lb9.entity.RecreationBase;
import com.company.lb9.service.TourismStatisticsService;
import com.company.lb9.view.main.MainView;
import com.vaadin.flow.component.ClickEvent;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.Notifications;
import io.jmix.flowui.component.grid.DataGrid;
import io.jmix.flowui.kit.component.button.JmixButton;
import io.jmix.flowui.view.*;
import org.springframework.beans.factory.annotation.Autowired;

@Route(value = "recreation-bases", layout = MainView.class)
@ViewController(id = "RecreationBase.list")
@ViewDescriptor(path = "recreation-base-list-view.xml")
@LookupComponent("recreationBasesDataGrid")
@DialogMode(width = "64em")
public class RecreationBaseListView extends StandardListView<RecreationBase> {

    @ViewComponent
    private DataGrid<RecreationBase> recreationBasesDataGrid;
    @ViewComponent
    private MessageBundle messageBundle;

    @Autowired
    private TourismStatisticsService tourismStatisticsService;
    @Autowired
    private Notifications notifications;

    @Subscribe(id = "avgDistanceButton", subject = "clickListener")
    public void onAvgDistanceButtonClick(final ClickEvent<JmixButton> event) {
        RecreationBase selected = recreationBasesDataGrid.getSingleSelectedItem();
        if (selected == null) {
            notifications.create(messageBundle.getMessage("selectRecreationBaseFirst")).show();
            return;
        }

        Double avgDistance = tourismStatisticsService.getAverageRouteDistance(selected.getId());
        String text = avgDistance != null
                ? messageBundle.formatMessage("avgDistanceResult", selected.getName(), avgDistance)
                : messageBundle.formatMessage("avgDistanceResultEmpty", selected.getName());
        notifications.create(text).show();
    }

    @Subscribe(id = "totalVisitedRoutesButton", subject = "clickListener")
    public void onTotalVisitedRoutesButtonClick(final ClickEvent<JmixButton> event) {
        RecreationBase selected = recreationBasesDataGrid.getSingleSelectedItem();
        if (selected == null) {
            notifications.create(messageBundle.getMessage("selectRecreationBaseFirst")).show();
            return;
        }

        long total = tourismStatisticsService.getTotalVisitedRouteCount(selected.getId());
        notifications.create(messageBundle.formatMessage("totalVisitedRoutesResult", selected.getName(), total)).show();
    }

    @Subscribe(id = "reloadByIdButton", subject = "clickListener")
    public void onReloadByIdButtonClick(final ClickEvent<JmixButton> event) {
        RecreationBase selected = recreationBasesDataGrid.getSingleSelectedItem();
        if (selected == null) {
            notifications.create(messageBundle.getMessage("selectRecreationBaseFirst")).show();
            return;
        }

        RecreationBase reloaded = tourismStatisticsService.getRecreationBaseById(selected.getId());
        notifications.create(messageBundle.formatMessage("reloadByIdResult", reloaded.getId(), reloaded.getName())).show();
    }
}
