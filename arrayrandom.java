 class arrayrandom {
    public static void main(String []args)
    {
        int arr[] = {1,2,3,4,5};
        int element = 99;
        int pos = 2;
        int newArr[] = new int[arr.length + 1];
         for (int i = 0; i < pos; i++) {
            newArr[i] = arr[i];
        }
        newArr[pos] = element;
        for (int i = pos; i < arr.length; i++) {
            newArr[i + 1] = arr[i];
        }
  System.out.println("Array after inserting element at position " + pos + ":");
        for (int num : newArr) {
            System.out.print(num + " ");
        }
    }
}
