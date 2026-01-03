package com.example.busapp;

import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.VaadinSession;

import java.util.List;

@Route("destination")
public class DestinationView extends VerticalLayout {

    public DestinationView() {

        // Root layout (dark background)
        setSizeFull();
        setAlignItems(Alignment.CENTER);
        setJustifyContentMode(JustifyContentMode.CENTER);
        getStyle()
                .set("background", "linear-gradient(135deg, #1e1e2f, #121212)")
                .set("padding", "40px");

        // Session check
        String startStop = (String) VaadinSession.getCurrent()
                .getAttribute("startStop");

        if (startStop == null) {
            UI.getCurrent().navigate("");
            return;
        }

        VaadinSession.getCurrent().setAttribute("startStop", null);

        // Card
        VerticalLayout card = new VerticalLayout();
        card.setWidth("620px");
        card.setAlignItems(Alignment.CENTER);
        card.setSpacing(true);
        card.getStyle()
                .set("border-radius", "16px")
                .set("padding", "36px")
                .set("background", "#f9f9f9")
                .set("box-shadow", "0 15px 40px rgba(0,0,0,0.6)");

        // Title
        H1 title = new H1("🚌 Bus Route Fare & Time Calculator");
        title.getStyle().set("text-align", "center");

        // Description
        Paragraph description = new Paragraph(
                "Routes shown in this system belong to Hangzhou Bus Line 21."
        );
        description.getStyle()
                .set("font-size", "16px")
                .set("color", "#555")
                .set("text-align", "center");

        // Question
        Paragraph question = new Paragraph("Where do you want to go?");
        question.getStyle()
                .set("font-size", "20px")
                .set("font-weight", "600");

        // Stops
        List<String> stops = List.of(
                "West Lake Stadium",
                "Zhejiang University Yuquan Campus",
                "Huanglong Sports Center",
                "Racecourse",
                "Qingfeng Village",
                "Zhejiang University Xixi Campus",
                "Wulin Gate–Macheng Road Intersection",
                "Second Long-Distance Hub Building"
        );

        // Advanced ComboBox
        ComboBox<String> endStop = new ComboBox<>("Destination Station");
        endStop.setItems(stops);
        endStop.setWidth("100%");
        endStop.getStyle()
                .set("--vaadin-input-field-height", "48px")
                .set("--vaadin-input-field-border-radius", "10px")
                .set("font-size", "16px");

        // Result
        Paragraph result = new Paragraph();
        result.getStyle()
                .set("font-size", "22px")
                .set("line-height", "1.7")
                .set("white-space", "pre-line")
                .set("margin-top", "20px")
                .set("color", "#222");

        // Button
        Button calculateButton = new Button("Calculate");
        calculateButton.getStyle()
                .set("background", "#00c853")
                .set("color", "white")
                .set("font-size", "18px")
                .set("border-radius", "10px")
                .set("padding", "12px 28px")
                .set("box-shadow", "0 6px 18px rgba(0,0,0,0.4)");

        calculateButton.addClickListener(e -> {

            String end = endStop.getValue();

            if (end == null || end.equals(startStop)) {
                Notification.show("Please select a valid destination");
                return;
            }

            int startIndex = stops.indexOf(startStop);
            int endIndex = stops.indexOf(end);

            int stopsCount = Math.abs(endIndex - startIndex);
            int travelTime = stopsCount * 3;
            int fare = 2 + (stopsCount / 3);

            result.setText(
                    "Route: " + startStop + " → " + end + "\n" +
                    "Stops traveled: " + stopsCount + "\n" +
                    "Estimated time: " + travelTime + " minutes\n" +
                    "Fare: " + fare + " yuan"
            );
        });

        card.add(title, description, question, endStop, calculateButton, result);
        add(card);
    }
}