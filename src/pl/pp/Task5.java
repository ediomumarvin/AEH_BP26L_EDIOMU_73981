package pl.pp;
public class Task5 {
    public static void main(String[] args){
        pattern('$', 5, 3);
    }

    public static void pattern(char symbol, int width, int height){
        for(int i = 0; i < height; i++) {
            for(int j = 0; j < width; j++){
                System.out.print(symbol);
            }
            System.out.println();
        }
    }
}
