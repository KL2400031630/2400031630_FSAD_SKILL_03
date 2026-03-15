package com.fsad.Skill3;

import com.fsad.Skill3.dao.HQLQueries;

public class App {

    public static void main(String[] args) {

        HQLQueries hql = new HQLQueries();

        hql.sortPriceAsc();
        hql.sortPriceDesc();
        hql.sortByQuantity();

        hql.firstThree();
        hql.nextThree();

        hql.countProducts();
        hql.countAvailable();

        hql.minMaxPrice();

        hql.groupByDescription();

        hql.priceRange(10000,60000);

        hql.nameStarts("L");
        hql.nameEnds("p");
        hql.nameContains("lap");

    }
}