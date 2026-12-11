class Solution(object):
    def canMakeSubsequence(self, s, t):
        n, m = len(s), len(t)
        INF = m + 1

        # pre[i]: number of chars of t consumed to match s[:i] greedily
        # (i.e. next free index in t), or INF if impossible
        pre = [INF] * (n + 1)
        pre[0] = 0
        j = 0
        for i in range(n):
            while j < m and t[j] != s[i]:
                j += 1
            if j == m:
                break
            j += 1
            pre[i + 1] = j

        # suf[i]: index in t where s[i:] starts matching when matched
        # from the right greedily, or -1 if impossible
        suf = [-1] * (n + 1)
        suf[n] = m
        j = m - 1
        for i in range(n - 1, -1, -1):
            while j >= 0 and t[j] != s[i]:
                j -= 1
            if j < 0:
                break
            suf[i] = j
            j -= 1

        # already a subsequence
        if pre[n] != INF:
            return True

        # replace s[k] with any letter: needs a free slot of t
        # between prefix s[:k] and suffix s[k+1:]
        for k in range(n):
            if pre[k] != INF and suf[k + 1] != -1 and pre[k] < suf[k + 1]:
                return True
        return False