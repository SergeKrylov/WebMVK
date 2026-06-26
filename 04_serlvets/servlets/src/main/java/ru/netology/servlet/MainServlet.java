//package ru.netology.servlet;
//
//import org.springframework.context.annotation.AnnotationConfigApplicationContext;
//import ru.netology.JavaConfig;
//import ru.netology.controller.PostController;
//import ru.netology.repository.PostRepository;
//import ru.netology.service.PostService;
//
//import javax.servlet.http.HttpServlet;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//
//public class MainServlet extends HttpServlet {
//
//    private static final String METHOD_GET = "GET";
//    private static final String METHOD_POST = "POST";
//    private static final String METHOD_DEL = "DELETE";
//    private static final String METHOD_POSTS = "/api/posts";
//    private static final String METHOD_POSTS_ID = "/api/posts/\\d+";
//
//    private PostController controller;
//
//    @Override
//    public void init() {
//
//        final AnnotationConfigApplicationContext context = new org.springframework.context.annotation.AnnotationConfigApplicationContext(JavaConfig.class);
//        controller = context.getBean(PostController.class);
//    }
//
//    @Override
//    protected void service(HttpServletRequest req, HttpServletResponse resp) {
//        // если деплоились в root context, то достаточно этого
//        try {
//            final var path = req.getRequestURI();
//            final var method = req.getMethod();
//            // primitive routing
//            if (path.equals(METHOD_POSTS)) {
//                if (method.equals(METHOD_GET)) {
//                    controller.all(resp);
//                    return;
//                }
//                if (method.equals(METHOD_POST)) {
//                    controller.save(req.getReader(), resp);
//                    return;
//                }
//            }
//            if (path.matches(METHOD_POSTS_ID)) {
//                // easy way
//                if (method.equals(METHOD_GET)) {
//                    final var id = Long.parseLong(path.substring(path.lastIndexOf("/")));
//                    controller.getById(id, resp);
//                    return;
//                }
//                if (method.equals(METHOD_DEL)) {
//                    // easy way
//                    final var id = Long.parseLong(path.substring(path.lastIndexOf("/")));
//                    controller.removeById(id, resp);
//                    return;
//                }
//                resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
//        }
//        } catch(Exception e){
//            e.printStackTrace();
//            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
//        }
//    }
//
//    private long extractId(String path) {
//        return Long.parseLong(path.substring(path.lastIndexOf("/") + 1));
//    }
//}
//
