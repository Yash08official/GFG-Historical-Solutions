
class Solution {
public:
    static const long long MOD = 1000000007;

    using Matrix = vector<vector<long long>>;

    Matrix multiply(Matrix a, Matrix b) {
        Matrix c(2, vector<long long>(2, 0));

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                for (int k = 0; k < 2; k++) {
                    c[i][j] = (c[i][j] +
                        a[i][k] * b[k][j]) % MOD;
                }
            }
        }

        return c;
    }

    int firstElement(int n) {
        Matrix result = {{1, 0}, {0, 1}};
        Matrix base = {{1, 1}, {1, 0}};

        while (n > 0) {
            if (n % 2 == 1) {
                result = multiply(result, base);
            }

            base = multiply(base, base);
            n /= 2;
        }

        return result[1][0];
    }
};
