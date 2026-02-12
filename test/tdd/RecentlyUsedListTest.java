package tdd;

import org.junit.Test;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

public class RecentlyUsedListTest {
    @Test
    public void listIsEmptyWhenInitialized() {
        RecentlyUsedList<String> list = new RecentlyUsedList<>();
        assertThat(list.getSize(), is(0));
    }
}
