package com.pedro.springcloud.msvc_clients.feign;

import com.pedro.springcloud.msvc_clients.model.Client;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;

@FeignClient(name = "msvc-users", url = "${msvc-users.url}")
public interface UserFeignClient {

    @GetMapping
    List<Client> listarUsuarios(); // Este método consumirá el endpoint que devuelve usuarios
}