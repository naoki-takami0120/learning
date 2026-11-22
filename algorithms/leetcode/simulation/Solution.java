class Solution {
    public List<String> fizzBuzz(int n) {

        List<String> ans = new ArrayList<String>();
        Map<Integer, String> fizzBuzzDict = new HashMap<Integer, String>();
        fizzBuzzDict.put(3, "Fizz");
        fizzBuzzDict.put(5, "Buzz");

        List<Integer> divisors = new ArrayList<Integer>(fizzBuzzDict.keySet());

        for (int num = 1; num <= n; num++) {
            String numAnsStr = "";
            for (Integer key : divisors) {
                if (num % key == 0) {
                    numAnsStr += fizzBuzzDict.get(key);
                }
            }
            if (numAnsStr.equals("")) {
                numAnsStr = Integer.toString(num);
            }
            ans.add(numAnsStr);
        }
        return ans;
    }
}
