package com.company.lb9.view.tourist;

import com.company.lb9.entity.Tourist;
import com.company.lb9.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.DialogMode;
import io.jmix.flowui.view.LookupComponent;
import io.jmix.flowui.view.StandardListView;
import io.jmix.flowui.view.ViewController;
import io.jmix.flowui.view.ViewDescriptor;

@Route(value = "tourists", layout = MainView.class)
@ViewController(id = "Tourist.list")
@ViewDescriptor(path = "tourist-list-view.xml")
@LookupComponent("touristsDataGrid")
@DialogMode(width = "64em")
public class TouristListView extends StandardListView<Tourist> {
}
