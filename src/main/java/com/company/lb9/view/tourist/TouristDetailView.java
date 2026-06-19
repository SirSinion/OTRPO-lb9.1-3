package com.company.lb9.view.tourist;

import com.company.lb9.entity.RecreationBase;
import com.company.lb9.entity.Tourist;
import com.company.lb9.entity.TouristRoute;
import com.company.lb9.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.component.listbox.JmixListBox;
import io.jmix.flowui.model.CollectionLoader;
import io.jmix.flowui.view.*;

import java.util.ArrayList;
import java.util.Objects;

@Route(value = "tourists/:id", layout = MainView.class)
@ViewController(id = "Tourist.detail")
@ViewDescriptor(path = "tourist-detail-view.xml")
@EditedEntityContainer("touristDc")
public class TouristDetailView extends StandardDetailView<Tourist> {

    @ViewComponent
    private JmixListBox<RecreationBase> recreationBaseField;
    @ViewComponent
    private CollectionLoader<TouristRoute> availableRoutesDl;

    @Subscribe
    public void onInit(final InitEvent event) {
        recreationBaseField.addValueChangeListener(e -> {
            RecreationBase newBase = e.getValue();
            boolean changed = !Objects.equals(getEditedEntity().getRecreationBase(), newBase);

            getEditedEntity().setRecreationBase(newBase);
            if (changed) {
                getEditedEntity().setRoutes(new ArrayList<>());
            }
            reloadAvailableRoutes(newBase);
        });
    }

    @Subscribe
    public void onReady(final ReadyEvent event) {
        RecreationBase recreationBase = getEditedEntity().getRecreationBase();
        recreationBaseField.setValue(recreationBase);
        reloadAvailableRoutes(recreationBase);
    }

    private void reloadAvailableRoutes(final RecreationBase recreationBase) {
        availableRoutesDl.setParameter("recreationBase", recreationBase);
        availableRoutesDl.load();
    }
}
