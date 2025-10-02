package staticexample;

import static staticexample.Application.PROCESSOR;
import static staticexample.Constant.APPLICATION;
import static staticexample.Constant.VERSION;
import static staticexample.MathUtil.sum;

public class StaticApp {
    public static void main(String[] args) {
        System.out.println(APPLICATION);
        System.out.println(VERSION);
        System.out.println(sum(1, 2, 3, 4, 5));

        Country.City city = new Country.City();
        city.setName("Bandung");
        System.out.println(city.getName());

        System.out.println(PROCESSOR);
    }
}