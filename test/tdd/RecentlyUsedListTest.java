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

    @Test
    public void canAddAndRetrieveItems() {
        RecentlyUsedList<String> list = new RecentlyUsedList<>();
        list.add("first");
        list.add("second");
        assertThat(list.get(0), is("second"));
        assertThat(list.get(1), is("first"));
    }

    @Test
    public void duplicatesAreMovedToFront() {
        RecentlyUsedList<String> list = new RecentlyUsedList<>();
        list.add("item1");
        list.add("item2");
        list.add("item1"); // Re-adding item1

        assertThat(list.getSize(), is(2));
        assertThat(list.get(0), is("item1"));
    }

    @Test(expected = IndexOutOfBoundsException.class)
    public void throwsExceptionForInvalidIndex() {
        RecentlyUsedList<String> list = new RecentlyUsedList<>();
        list.get(5);
    }
}
