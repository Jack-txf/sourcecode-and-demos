package com.feng.trans.controller;

import com.feng.trans.common.R;
import com.feng.trans.entity.Account;
import com.feng.trans.service.AccountService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * (Account)表控制层
 *
 * @author makejava
 * @since 2025-01-21 15:21:46
 */
@RestController
@RequestMapping("/account")
public class AccountController {
    /**
     * 服务对象
     */
    @Resource
    private AccountService accountService;


    @PostMapping("/add1")
    public R add(@RequestBody Account account) {
        accountService.saveSimple1(account);
        return R.success();
    }

    @PostMapping("/add2")
    public R add2(@RequestBody Account account) {
        accountService.saveSimple2(account);
        return R.success();
    }

    @PostMapping("/add3")
    public R add3(@RequestBody Account account) {
        accountService.saveSimple3(account);
        return R.success();
    }

    @PostMapping("/add4update")
    public R add4update(@RequestBody Account account) {
        accountService.saveSimple4(account);
        return R.success();
    }

    @PostMapping("/add5")
    public R add5(@RequestBody Account account) {
        accountService.saveSimple5(account);
        return R.success();
    }

    @PostMapping("/add6")
    public R add6(@RequestBody Account account) {
        accountService.saveSimple6(account);
        return R.success();
    }

    // 7.源码追踪
    @PostMapping("/add7")
    public R add7(@RequestBody Account account) {
        accountService.saveSimple7(account);
        return R.success();
    }
}

