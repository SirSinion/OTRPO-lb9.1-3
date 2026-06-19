package com.company.lb9.view.recreationbase;

import com.company.lb9.entity.RecreationBase;
import com.company.lb9.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.EditedEntityContainer;
import io.jmix.flowui.view.StandardDetailView;
import io.jmix.flowui.view.ViewController;
import io.jmix.flowui.view.ViewDescriptor;

@Route(value = "recreation-bases/:id", layout = MainView.class)
@ViewController(id = "RecreationBase.detail")
@ViewDescriptor(path = "recreation-base-detail-view.xml")
@EditedEntityContainer("recreationBaseDc")
public class RecreationBaseDetailView extends StandardDetailView<RecreationBase> {
}
