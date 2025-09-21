class arraylast{

    public static void main(String []args)
    {
        int arr[] = {1,2,3,4,5};
        int element = 99;
        int newArr[] = new int[arr.length + 1];
        for (int i = 0; i <arr.length; i++) {
            newArr[i] = arr[i];
        }
        newArr[newArr.length - 1] = element;
        System.out.println("Array after inserting element at last position:");
        for (int num : newArr) {
            System.out.print(num + " ");
        }
    }
}