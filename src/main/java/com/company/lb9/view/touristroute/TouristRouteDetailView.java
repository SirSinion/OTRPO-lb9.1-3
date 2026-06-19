package com.company.lb9.view.touristroute;

import com.company.lb9.entity.RecreationBase;
import com.company.lb9.entity.TouristRoute;
import com.company.lb9.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.component.listbox.JmixListBox;
import io.jmix.flowui.view.*;

@Route(value = "tourist-routes/:id", layout = MainView.class)
@ViewController(id = "TouristRoute.detail")
@ViewDescriptor(path = "tourist-route-detail-view.xml")
@EditedEntityContainer("touristRouteDc")
public class TouristRouteDetailView extends StandardDetailView<TouristRoute> {

    @ViewComponent
    private JmixListBox<RecreationBase> recreationBaseField;

    @Subscribe
    public void onInit(final InitEvent event) {
        recreationBaseField.addValueChangeListener(e ->
                getEditedEntity().setRecreationBase(e.getValue()));
    }

    @Subscribe
    public void onReady(final ReadyEvent event) {
        recreationBaseField.setValue(getEditedEntity().getRecreationBase());
    }
}
