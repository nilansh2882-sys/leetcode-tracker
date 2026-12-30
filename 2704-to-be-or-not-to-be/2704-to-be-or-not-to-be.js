
var expect = function(val) {
    return {
        toBe: function(n) {
            if (val === n) {
                return true;
            }
            throw new Error("Not Equal");
        },

        notToBe: function(n) {
            if (val !== n) {
                return true;
            }
            throw new Error("Equal");
        }
    };
};
