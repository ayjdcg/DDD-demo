package dto;

/**
 * 粮仓
 * @author czg
 * @create 2026-12-15 11:31
 */
public class Granary {


    private Integer balance;

    public void add(Integer num) {
        balance += num;
    }

    public void reduce(Integer num) {
        balance -= num;
    }

}
