class Solution {
    public ArrayList<Integer> getAlternates(int arr[]) {
    int n = arr.length;
        ArrayList<Integer> alt = new ArrayList<>();

    for (int i = 0; i < n; i +=2) {
    alt.add(arr[i]);
    } 
    return alt;
        
    }
}