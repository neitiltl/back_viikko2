package viikko2.harjoitus.web;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import friendList.Friend;

@Controller
public class FriendController {

    public static List<Friend> friends = new ArrayList<>();

    static {
        friends.add(new Friend("Minna", "Minnanen"));
        friends.add(new Friend("Tanja", "Tanjanen"));
        friends.add(new Friend("Jukka", "Jukkanen"));
    }

    @GetMapping("/friends")
    public String showFriends(Model model) {
        model.addAttribute("frendit", friends);
        return "friends";
    }

}
