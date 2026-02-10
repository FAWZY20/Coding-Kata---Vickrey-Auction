package org.VickreyAuction.models;

import java.util.ArrayList;
import java.util.List;

public class Bidder {

    private String name;

    private List<Integer> listprix = new ArrayList<>();

    public Bidder(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Integer> getListprix() {
        return listprix;
    }

    public void setListprix(List<Integer> listprix) {
        this.listprix = listprix;
    }

}
