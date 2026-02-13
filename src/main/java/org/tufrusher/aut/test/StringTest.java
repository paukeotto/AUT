package org.tufrusher.aut.test;

/**
 * @author 璃樘鼎臻
 * @since 2026/2/13 14:58
 **/
public class StringTest {
    private Shit shit;
    public boolean isRunYear(Integer year) {
        if(year==null){
            throw new RuntimeException("year is null");
        }else{
            System.out.println(shit.print2("abc"));
            System.out.println(shit.print2("cba"));
            if(year%4!=0) {
                return false;
            }else{
                if(year%100!=0){
                    return true;
                }else{
                    return year % 400 == 0;
                }
            }
        }
    }
}
