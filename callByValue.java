// Call by value

public class CallByValue {
    static void main() {
        int x = 4;  // int x =4,y = 5;
        int y = 5;
        System.out.println(x + " " + y); // 4,5
        addTen(x,y);  // function outside copy data are erased
        System.out.println(x + " " + y); // 4,5
    }
    static void addTen(int x,int y){
        x = x +10;   // copy x ,y
        y = y+10;     //     4, 5
                      //     14 ,15

    }

}
  // output = 4,5
 //           4,5

// java are only support call by value
// Not support are call by referance in java