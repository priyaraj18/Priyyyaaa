class arrayfirst{
    public static void main(String []args)
    {
        int arr[] = {1,2,3,4,5};
        int n = arr.length;
        int x = 5;
        int newArr[] = new int[n + 1];
         newArr[0] = x;
          for (int i = 0; i < n; i++) {
               newArr[i + 1] = arr[i];
          }
          System.out.println("Array insert");
          for (int i = 0; i < newArr.length; i++) {
              System.out.print(newArr[i] + " ");
          }
    }
}