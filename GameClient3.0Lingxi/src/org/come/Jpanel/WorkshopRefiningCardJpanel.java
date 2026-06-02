package org.come.Jpanel;

import java.awt.CardLayout;
import java.awt.Dimension;

import javax.swing.JPanel;

public class WorkshopRefiningCardJpanel extends JPanel {

    private CardLayout car;
    private RefiningEquiJpanel equiJpanel;
    private RefinersJpanel refinersJpanel;
    private SetsynthesisJpanel setsynthesisJpanel;
    private GemRefineryMainJpanel gemRefineryMainJpanel;

    public WorkshopRefiningCardJpanel() {

        car = new CardLayout();
        this.setPreferredSize(new Dimension(562, 520));
        this.setLayout(car);
        this.setOpaque(false);
        equiJpanel = new RefiningEquiJpanel();
        this.add(equiJpanel, "l1");
        refinersJpanel = new RefinersJpanel();
        this.add(refinersJpanel, "l3");
        setsynthesisJpanel = new SetsynthesisJpanel();
        this.add(setsynthesisJpanel, "l4");
        gemRefineryMainJpanel = new GemRefineryMainJpanel();
        this.add(gemRefineryMainJpanel, "l5");
    }

    public CardLayout getCar() {
        return car;
    }

    public void setCar(CardLayout car) {
        this.car = car;
    }

    public RefinersJpanel getRefinersJpanel() {
        return refinersJpanel;
    }

    public void setRefinersJpanel(RefinersJpanel refinersJpanel) {
        this.refinersJpanel = refinersJpanel;
    }

    public SetsynthesisJpanel getSetsynthesisJpanel() {
        return setsynthesisJpanel;
    }

    public void setSetsynthesisJpanel(SetsynthesisJpanel setsynthesisJpanel) {
        this.setsynthesisJpanel = setsynthesisJpanel;
    }

    public RefiningEquiJpanel getEquiJpanel() {
        return equiJpanel;
    }

    public void setEquiJpanel(RefiningEquiJpanel equiJpanel) {
        this.equiJpanel = equiJpanel;
    }

    public GemRefineryMainJpanel getGemRefineryMainJpanel() {
        return gemRefineryMainJpanel;
    }

    public void setGemRefineryMainJpanel(GemRefineryMainJpanel gemRefineryMainJpanel) {
        this.gemRefineryMainJpanel = gemRefineryMainJpanel;
    }

}
