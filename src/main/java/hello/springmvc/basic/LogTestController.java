package hello.springmvc.basic;

import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@Slf4j
@RestController
public class LogTestController {

    // @Slf4j 를 Class 레벨에 선언하면 아래의 Logger을 선언하지 않아도 된다.
    //private final Logger log = LoggerFactory.getLogger(getClass());

    @RequestMapping("/log-test")
    public String logTest(){
        String name = "Spring";

        System.out.println("name = " + name);
        // log.debug("name = " + name); <-- 이러면 log.debug 메서드 호출전에 괄호 안 + 연산을 먼저 한다.

        log.trace(" trace log = {}" , name);
        log.debug(" debug log = {}" , name);
        log.info(" info log = {}" , name);
        log.warn(" warn log = {}" , name);
        log.error(" warn log = {}" , name);

        return "ok";
    }
}
