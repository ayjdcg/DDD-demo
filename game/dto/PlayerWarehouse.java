package dto;

import java.util.List;
import java.util.Objects;

/**
 * 玩家的主要资源
 * @author czg
 * @create 2026-12-15 11:29
 */
public class PlayerWarehouse {

    private Granary granary;

    enum moneyType {
        PUBLIC,PRIVATE
    }

    private Integer publicFunds;

    private Integer privateSalary;

    private List<Soldier> soldiers;

    /**
     * 粮食+
     * @param num
     */
    public void granaryAdd(Integer num) {
        granary.add(num);
    }

    /**
     * 粮食-
     * @param num
     */
    public void granaryReduce(Integer num) {
        granary.reduce(num);
    }

    /**
     * 资金变化
     * @param num
     */
    public void moneyChange(Integer num ,moneyType type) {
        if (type == moneyType.PUBLIC) {
            publicFunds += num;
        }
        if (type == moneyType.PRIVATE) {
            privateSalary += num;
        }
    }

    /**
     * 给**花钱
     * @param num
     * @param objects
     */
    public void moneySpend(Integer num , Objects objects) {

    }





}
