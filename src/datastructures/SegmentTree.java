package datastructures;

public class SegmentTree {

    int[] tree;

    int n;

    public SegmentTree(
            int[] arr) {

        n = arr.length;

        tree =
                new int[4*n];

        build(
                arr,
                1,
                0,
                n-1);
    }

    private void build(
            int[] arr,
            int node,
            int start,
            int end) {

        if(start == end) {

            tree[node] =
                    arr[start];
        }
        else {

            int mid =
                    (start+end)/2;

            build(
                    arr,
                    node*2,
                    start,
                    mid);

            build(
                    arr,
                    node*2+1,
                    mid+1,
                    end);

            tree[node] =
                    tree[node*2]
                    +
                    tree[node*2+1];
        }
    }

    public int query(
            int left,
            int right) {

        return queryUtil(
                1,
                0,
                n-1,
                left,
                right);
    }

    private int queryUtil(
            int node,
            int start,
            int end,
            int left,
            int right) {

        if(right < start
                || end < left)

            return 0;

        if(left <= start
                && end <= right)

            return tree[node];

        int mid =
                (start+end)/2;

        return queryUtil(
                node*2,
                start,
                mid,
                left,
                right)

                +

                queryUtil(
                        node*2+1,
                        mid+1,
                        end,
                        left,
                        right);
    }
}