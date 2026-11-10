import java.util.*;

public class hardQuesArr {
    // public static int ncr(int n, int r){
    //     int ans=1;
    //     for(int i=0;i<r;i++){
    //         ans=ans*(r-i);
    //         ans=ans/(i+1);
    //     }
    //     return ans;
    // }
    public static ArrayList<Integer> generateRow(int row){
        long ans=1;
        ArrayList<Integer>ansRow= new ArrayList<>();
        ansRow.add((int)ans);
        for(int i=1;i<row;i++){
            ans=ans*(row-i);
            ans/=i;
            ansRow.add((int)ans);
        }
        return ansRow;
    }
    public static ArrayList<ArrayList<Integer>> pascalTri(int n){
        ArrayList<ArrayList<Integer>> ans= new ArrayList<>();
        for(int row=1;row<n;row++){
            ans.add(generateRow(row));
        }
        return ans;
    }
    public static void main(String args[]){
        Scanner s= new Scanner(System.in);

        // Print that specific element of the pascal triangle
       
        /*
         
        System.out.println("Which rows element do you want? ");
         int rowNo= s.nextInt();
         System.out.println("Which column element do you want? ");
         int colNo= s.nextInt();
         int ans=1;
         int n=rowNo-1;
         int r=colNo-1;
         for(int i=0;i<=r;i++){
             ans*=(n-i);
             ans/=(i+1);
         }
         System.out.println(ans);
         */
       

       // Print that specific row of the pascal triangle
       /*
       
       */
      System.out.println("Give the row number: ");
      int rowNo=s.nextInt();
      ArrayList<ArrayList<Integer>> ans= pascalTri(rowNo);
      for (List<Integer> it : ans) {
          for ( int ele: it) {
              System.out.print(ele+" ");
          }
          System.out.println();
      }
    }
}
