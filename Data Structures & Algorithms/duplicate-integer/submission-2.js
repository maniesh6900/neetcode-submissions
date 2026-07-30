class Solution {
    /**
     * @param {number[]} nums
     * @return {boolean}
     */
    hasDuplicate(nums) {
           const newNum = new Set();
    
    for( const num of nums){
        if(newNum.has(num))
            return true 
            newNum.add(num);
        
    }
    return false
}
}

