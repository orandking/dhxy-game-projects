package org.come.feixingqi;
import java.util.List;

public class FeixingResult {
    public List<Feixing> getFeixings()
    {
        return feixings;
    }
    public void setMounts(List<Feixing> feixings)
    {
        this.feixings = feixings;
    }
    private List<Feixing> feixings;
}
