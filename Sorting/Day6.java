public class Day6 {

    public static void starPrinting(int height){
        for(int line=0;line<height;line++){
            for(int star=0;star<=line;star++){
                System.out.print("* ");
            }
            System.out.println("");
        }

    }
    public static void invertedStarPrinting(int height){
        for(int line=0;line<height;line++){
            for(int star=0;star<height-line;star++){
                System.out.print("* ");
            }
            System.out.println("");
        }
    }
    public static void halfPyramid(int height){
        for(int line=1;line<=height;line++){
            for(int num=1;num<=line;num++){
                System.out.print(num);
            }
            System.out.println("");
        }
    }

    public static void chracterPrinting(int height){
        char current='A';
        for(int line=0;line<height;line++){
            for(int num=0;num<=line;num++){
                System.out.print(current);
                current++;
            }
            System.out.println("");
        }
    }

    // public static void hollowReactangle(int length,int bredth){
    //     for(int line=0;line<length;line++){
    //         for(int star=0;star<bredth;star++){
    //             if((line==0 && line==length-1)&&(star==0 && star==bredth-1)){
    //                 System.out.print("* ");
    //             }
    //         }
    //         System.out.println("");
    //     }
    // }
    public static void main(String[] args){
        // hollowReactangle(4,5);
        
    }
}
