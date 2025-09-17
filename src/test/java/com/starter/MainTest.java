package com.starter;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import java.io.IOException;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Supplier;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {
  private static class Captor<T> implements Consumer<T>, Supplier<Optional<T>> {
    private Optional<T> value;

    @Override
    public void accept(T t) {
      value = Optional.ofNullable(t);
    }

    @Override
    public Optional<T> get() {
      return value;
    }
  }

  Captor<String> captor;

  @BeforeEach
  void setup() {
    captor = new Captor<>();
    Main.setOutputConsumer(captor);
  }

  @AfterEach
  void teardown() {
    Main.setOutputConsumer(Main::printOutput);
  }

  @Test
  void itRuns() throws IOException, InterruptedException {
    String[] input = {};
    assertDoesNotThrow(() -> Main.main(input));
    assertThat(
        captor.get(),
        is(
            Optional.of(
                "userId,id,title,completed\n"
                    + "1, 1, delectus aut autem, false\n"
                    + "1, 2, quis ut nam facilis et officia qui, false\n"
                    + "1, 3, fugiat veniam minus, false\n"
                    + "1, 4, et porro tempora, true\n"
                    + "1, 5, laboriosam mollitia et enim quasi adipisci quia provident illum,"
                    + " false\n"
                    + "1, 6, qui ullam ratione quibusdam voluptatem quia omnis, false\n"
                    + "1, 7, illo expedita consequatur quia in, false\n"
                    + "1, 8, quo adipisci enim quam ut ab, true\n"
                    + "1, 9, molestiae perspiciatis ipsa, false\n"
                    + "1, 10, illo est ratione doloremque quia maiores aut, true\n"
                    + "1, 11, vero rerum temporibus dolor, true\n"
                    + "1, 12, ipsa repellendus fugit nisi, true\n"
                    + "1, 13, et doloremque nulla, false\n"
                    + "1, 14, repellendus sunt dolores architecto voluptatum, true\n"
                    + "1, 15, ab voluptatum amet voluptas, true\n"
                    + "1, 16, accusamus eos facilis sint et aut voluptatem, true\n"
                    + "1, 17, quo laboriosam deleniti aut qui, true\n"
                    + "1, 18, dolorum est consequatur ea mollitia in culpa, false\n"
                    + "1, 19, molestiae ipsa aut voluptatibus pariatur dolor nihil, true\n"
                    + "1, 20, ullam nobis libero sapiente ad optio sint, true\n"
                    + "2, 21, suscipit repellat esse quibusdam voluptatem incidunt, false\n"
                    + "2, 22, distinctio vitae autem nihil ut molestias quo, true\n"
                    + "2, 23, et itaque necessitatibus maxime molestiae qui quas velit, false\n"
                    + "2, 24, adipisci non ad dicta qui amet quaerat doloribus ea, false\n"
                    + "2, 25, voluptas quo tenetur perspiciatis explicabo natus, true\n"
                    + "2, 26, aliquam aut quasi, true\n"
                    + "2, 27, veritatis pariatur delectus, true\n"
                    + "2, 28, nesciunt totam sit blanditiis sit, false\n"
                    + "2, 29, laborum aut in quam, false\n"
                    + "2, 30, nemo perspiciatis repellat ut dolor libero commodi blanditiis omnis,"
                    + " true\n"
                    + "2, 31, repudiandae totam in est sint facere fuga, false\n"
                    + "2, 32, earum doloribus ea doloremque quis, false\n"
                    + "2, 33, sint sit aut vero, false\n"
                    + "2, 34, porro aut necessitatibus eaque distinctio, false\n"
                    + "2, 35, repellendus veritatis molestias dicta incidunt, true\n"
                    + "2, 36, excepturi deleniti adipisci voluptatem et neque optio illum ad,"
                    + " true\n"
                    + "2, 37, sunt cum tempora, false\n"
                    + "2, 38, totam quia non, false\n"
                    + "2, 39, doloremque quibusdam asperiores libero corrupti illum qui omnis,"
                    + " false\n"
                    + "2, 40, totam atque quo nesciunt, true\n"
                    + "3, 41, aliquid amet impedit consequatur aspernatur placeat eaque fugiat"
                    + " suscipit, false\n"
                    + "3, 42, rerum perferendis error quia ut eveniet, false\n"
                    + "3, 43, tempore ut sint quis recusandae, true\n"
                    + "3, 44, cum debitis quis accusamus doloremque ipsa natus sapiente omnis,"
                    + " true\n"
                    + "3, 45, velit soluta adipisci molestias reiciendis harum, false\n"
                    + "3, 46, vel voluptatem repellat nihil placeat corporis, false\n"
                    + "3, 47, nam qui rerum fugiat accusamus, false\n"
                    + "3, 48, sit reprehenderit omnis quia, false\n"
                    + "3, 49, ut necessitatibus aut maiores debitis officia blanditiis velit et,"
                    + " false\n"
                    + "3, 50, cupiditate necessitatibus ullam aut quis dolor voluptate, true\n"
                    + "3, 51, distinctio exercitationem ab doloribus, false\n"
                    + "3, 52, nesciunt dolorum quis recusandae ad pariatur ratione, false\n"
                    + "3, 53, qui labore est occaecati recusandae aliquid quam, false\n"
                    + "3, 54, quis et est ut voluptate quam dolor, true\n"
                    + "3, 55, voluptatum omnis minima qui occaecati provident nulla voluptatem"
                    + " ratione, true\n"
                    + "3, 56, deleniti ea temporibus enim, true\n"
                    + "3, 57, pariatur et magnam ea doloribus similique voluptatem rerum quia,"
                    + " false\n"
                    + "3, 58, est dicta totam qui explicabo doloribus qui dignissimos, false\n"
                    + "3, 59, perspiciatis velit id laborum placeat iusto et aliquam odio, false\n"
                    + "3, 60, et sequi qui architecto ut adipisci, true\n"
                    + "4, 61, odit optio omnis qui sunt, true\n"
                    + "4, 62, et placeat et tempore aspernatur sint numquam, false\n"
                    + "4, 63, doloremque aut dolores quidem fuga qui nulla, true\n"
                    + "4, 64, voluptas consequatur qui ut quia magnam nemo esse, false\n"
                    + "4, 65, fugiat pariatur ratione ut asperiores necessitatibus magni, false\n"
                    + "4, 66, rerum eum molestias autem voluptatum sit optio, false\n"
                    + "4, 67, quia voluptatibus voluptatem quos similique maiores repellat, false\n"
                    + "4, 68, aut id perspiciatis voluptatem iusto, false\n"
                    + "4, 69, doloribus sint dolorum ab adipisci itaque dignissimos aliquam"
                    + " suscipit, false\n"
                    + "4, 70, ut sequi accusantium et mollitia delectus sunt, false\n"
                    + "4, 71, aut velit saepe ullam, false\n"
                    + "4, 72, praesentium facilis facere quis harum voluptatibus voluptatem eum,"
                    + " false\n"
                    + "4, 73, sint amet quia totam corporis qui exercitationem commodi, true\n"
                    + "4, 74, expedita tempore nobis eveniet laborum maiores, false\n"
                    + "4, 75, occaecati adipisci est possimus totam, false\n"
                    + "4, 76, sequi dolorem sed, true\n"
                    + "4, 77, maiores aut nesciunt delectus exercitationem vel assumenda eligendi"
                    + " at, false\n"
                    + "4, 78, reiciendis est magnam amet nemo iste recusandae impedit quaerat,"
                    + " false\n"
                    + "4, 79, eum ipsa maxime ut, true\n"
                    + "4, 80, tempore molestias dolores rerum sequi voluptates ipsum consequatur,"
                    + " true\n"
                    + "5, 81, suscipit qui totam, true\n"
                    + "5, 82, voluptates eum voluptas et dicta, false\n"
                    + "5, 83, quidem at rerum quis ex aut sit quam, true\n"
                    + "5, 84, sunt veritatis ut voluptate, false\n"
                    + "5, 85, et quia ad iste a, true\n"
                    + "5, 86, incidunt ut saepe autem, true\n"
                    + "5, 87, laudantium quae eligendi consequatur quia et vero autem, true\n"
                    + "5, 88, vitae aut excepturi laboriosam sint aliquam et et accusantium,"
                    + " false\n"
                    + "5, 89, sequi ut omnis et, true\n"
                    + "5, 90, molestiae nisi accusantium tenetur dolorem et, true\n"
                    + "5, 91, nulla quis consequatur saepe qui id expedita, true\n"
                    + "5, 92, in omnis laboriosam, true\n"
                    + "5, 93, odio iure consequatur molestiae quibusdam necessitatibus quia sint,"
                    + " true\n"
                    + "5, 94, facilis modi saepe mollitia, false\n"
                    + "5, 95, vel nihil et molestiae iusto assumenda nemo quo ut, true\n"
                    + "5, 96, nobis suscipit ducimus enim asperiores voluptas, false\n"
                    + "5, 97, dolorum laboriosam eos qui iure aliquam, false\n"
                    + "5, 98, debitis accusantium ut quo facilis nihil quis sapiente"
                    + " necessitatibus, true\n"
                    + "5, 99, neque voluptates ratione, false\n"
                    + "5, 100, excepturi a et neque qui expedita vel voluptate, false\n"
                    + "6, 101, explicabo enim cumque porro aperiam occaecati minima, false\n"
                    + "6, 102, sed ab consequatur, false\n"
                    + "6, 103, non sunt delectus illo nulla tenetur enim omnis, false\n"
                    + "6, 104, excepturi non laudantium quo, false\n"
                    + "6, 105, totam quia dolorem et illum repellat voluptas optio, true\n"
                    + "6, 106, ad illo quis voluptatem temporibus, true\n"
                    + "6, 107, praesentium facilis omnis laudantium fugit ad iusto nihil nesciunt,"
                    + " false\n"
                    + "6, 108, a eos eaque nihil et exercitationem incidunt delectus, true\n"
                    + "6, 109, autem temporibus harum quisquam in culpa, true\n"
                    + "6, 110, aut aut ea corporis, true\n"
                    + "6, 111, magni accusantium labore et id quis provident, false\n"
                    + "6, 112, consectetur impedit quisquam qui deserunt non rerum consequuntur"
                    + " eius, false\n"
                    + "6, 113, quia atque aliquam sunt impedit voluptatum rerum assumenda nisi,"
                    + " false\n"
                    + "6, 114, cupiditate quos possimus corporis quisquam exercitationem beatae,"
                    + " false\n"
                    + "6, 115, sed et ea eum, false\n"
                    + "6, 116, ipsa dolores vel facilis ut, true\n"
                    + "6, 117, sequi quae est et qui qui eveniet asperiores, false\n"
                    + "6, 118, quia modi consequatur vero fugiat, false\n"
                    + "6, 119, corporis ducimus ea perspiciatis iste, false\n"
                    + "6, 120, dolorem laboriosam vel voluptas et aliquam quasi, false\n"
                    + "7, 121, inventore aut nihil minima laudantium hic qui omnis, true\n"
                    + "7, 122, provident aut nobis culpa, true\n"
                    + "7, 123, esse et quis iste est earum aut impedit, false\n"
                    + "7, 124, qui consectetur id, false\n"
                    + "7, 125, aut quasi autem iste tempore illum possimus, false\n"
                    + "7, 126, ut asperiores perspiciatis veniam ipsum rerum saepe, true\n"
                    + "7, 127, voluptatem libero consectetur rerum ut, true\n"
                    + "7, 128, eius omnis est qui voluptatem autem, false\n"
                    + "7, 129, rerum culpa quis harum, false\n"
                    + "7, 130, nulla aliquid eveniet harum laborum libero alias ut unde, true\n"
                    + "7, 131, qui ea incidunt quis, false\n"
                    + "7, 132, qui molestiae voluptatibus velit iure harum quisquam, true\n"
                    + "7, 133, et labore eos enim rerum consequatur sunt, true\n"
                    + "7, 134, molestiae doloribus et laborum quod ea, false\n"
                    + "7, 135, facere ipsa nam eum voluptates reiciendis vero qui, false\n"
                    + "7, 136, asperiores illo tempora fuga sed ut quasi adipisci, false\n"
                    + "7, 137, qui sit non, false\n"
                    + "7, 138, placeat minima consequatur rem qui ut, true\n"
                    + "7, 139, consequatur doloribus id possimus voluptas a voluptatem, false\n"
                    + "7, 140, aut consectetur in blanditiis deserunt quia sed laboriosam, true\n"
                    + "8, 141, explicabo consectetur debitis voluptates quas quae culpa rerum non,"
                    + " true\n"
                    + "8, 142, maiores accusantium architecto necessitatibus reiciendis ea aut,"
                    + " true\n"
                    + "8, 143, eum non recusandae cupiditate animi, false\n"
                    + "8, 144, ut eum exercitationem sint, false\n"
                    + "8, 145, beatae qui ullam incidunt voluptatem non nisi aliquam, false\n"
                    + "8, 146, molestiae suscipit ratione nihil odio libero impedit vero totam,"
                    + " true\n"
                    + "8, 147, eum itaque quod reprehenderit et facilis dolor autem ut, true\n"
                    + "8, 148, esse quas et quo quasi exercitationem, false\n"
                    + "8, 149, animi voluptas quod perferendis est, false\n"
                    + "8, 150, eos amet tempore laudantium fugit a, false\n"
                    + "8, 151, accusamus adipisci dicta qui quo ea explicabo sed vero, true\n"
                    + "8, 152, odit eligendi recusandae doloremque cumque non, false\n"
                    + "8, 153, ea aperiam consequatur qui repellat eos, false\n"
                    + "8, 154, rerum non ex sapiente, true\n"
                    + "8, 155, voluptatem nobis consequatur et assumenda magnam, true\n"
                    + "8, 156, nam quia quia nulla repellat assumenda quibusdam sit nobis, true\n"
                    + "8, 157, dolorem veniam quisquam deserunt repellendus, true\n"
                    + "8, 158, debitis vitae delectus et harum accusamus aut deleniti a, true\n"
                    + "8, 159, debitis adipisci quibusdam aliquam sed dolore ea praesentium nobis,"
                    + " true\n"
                    + "8, 160, et praesentium aliquam est, false\n"
                    + "9, 161, ex hic consequuntur earum omnis alias ut occaecati culpa, true\n"
                    + "9, 162, omnis laboriosam molestias animi sunt dolore, true\n"
                    + "9, 163, natus corrupti maxime laudantium et voluptatem laboriosam odit,"
                    + " false\n"
                    + "9, 164, reprehenderit quos aut aut consequatur est sed, false\n"
                    + "9, 165, fugiat perferendis sed aut quidem, false\n"
                    + "9, 166, quos quo possimus suscipit minima ut, false\n"
                    + "9, 167, et quis minus quo a asperiores molestiae, false\n"
                    + "9, 168, recusandae quia qui sunt libero, false\n"
                    + "9, 169, ea odio perferendis officiis, true\n"
                    + "9, 170, quisquam aliquam quia doloribus aut, false\n"
                    + "9, 171, fugiat aut voluptatibus corrupti deleniti velit iste odio, true\n"
                    + "9, 172, et provident amet rerum consectetur et voluptatum, false\n"
                    + "9, 173, harum ad aperiam quis, false\n"
                    + "9, 174, similique aut quo, false\n"
                    + "9, 175, laudantium eius officia perferendis provident perspiciatis"
                    + " asperiores, true\n"
                    + "9, 176, magni soluta corrupti ut maiores rem quidem, false\n"
                    + "9, 177, et placeat temporibus voluptas est tempora quos quibusdam, false\n"
                    + "9, 178, nesciunt itaque commodi tempore, true\n"
                    + "9, 179, omnis consequuntur cupiditate impedit itaque ipsam quo, true\n"
                    + "9, 180, debitis nisi et dolorem repellat et, true\n"
                    + "10, 181, ut cupiditate sequi aliquam fuga maiores, false\n"
                    + "10, 182, inventore saepe cumque et aut illum enim, true\n"
                    + "10, 183, omnis nulla eum aliquam distinctio, true\n"
                    + "10, 184, molestias modi perferendis perspiciatis, false\n"
                    + "10, 185, voluptates dignissimos sed doloribus animi quaerat aut, false\n"
                    + "10, 186, explicabo odio est et, false\n"
                    + "10, 187, consequuntur animi possimus, false\n"
                    + "10, 188, vel non beatae est, true\n"
                    + "10, 189, culpa eius et voluptatem et, true\n"
                    + "10, 190, accusamus sint iusto et voluptatem exercitationem, true\n"
                    + "10, 191, temporibus atque distinctio omnis eius impedit tempore molestias"
                    + " pariatur, true\n"
                    + "10, 192, ut quas possimus exercitationem sint voluptates, false\n"
                    + "10, 193, rerum debitis voluptatem qui eveniet tempora distinctio a, true\n"
                    + "10, 194, sed ut vero sit molestiae, false\n"
                    + "10, 195, rerum ex veniam mollitia voluptatibus pariatur, true\n"
                    + "10, 196, consequuntur aut ut fugit similique, true\n"
                    + "10, 197, dignissimos quo nobis earum saepe, true\n"
                    + "10, 198, quis eius est sint explicabo, true\n"
                    + "10, 199, numquam repellendus a magnam, true\n"
                    + "10, 200, ipsam aperiam voluptates qui, false\n")));
  }

  @Test
  void itRunsAgain() throws IOException, InterruptedException {
    String[] input = {"1"};
    assertDoesNotThrow(() -> Main.main(input));
    assertThat(
        captor.get(),
        is(Optional.of("userId,id,title,completed\n" + "1, 1, delectus aut autem, false\n")));
  }

  @Test
  void itRunsAgainAgain() throws IOException, InterruptedException {
    String[] input = {"1", "true"};
    assertDoesNotThrow(() -> Main.main(input));
    assertThat(captor.get(), is(Optional.of("userId,id,title\n" + "1, 1, delectus aut autem\n")));
  }
}
