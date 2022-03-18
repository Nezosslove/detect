package com.gdctjt.authority.security.userdetail;

import java.util.Collection;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

/**
 * 用户详情
 * @author chenguang
 * @date 2020-06-12 16:47:59
 */
public class UserDetail implements UserDetails {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	private String username;
	private String password;
	private String userId;
	private String originalName; //用户的真实姓名
	private String status; // 当前帐号的状态

	public UserDetail(String username, String password, String userId) {
		super();
		this.username = username;
		this.password = password;
		this.userId = userId;
	}

	public UserDetail() {
		super();
	}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		return null;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	@Override
	public String getPassword() {
		return password;
	}

	@Override
	public String getUsername() {
		return username;
	}

	@Override
	public boolean isAccountNonExpired() {
		return true;
	}

	@Override
	public boolean isAccountNonLocked() {
		return true;
	}

	@Override
	public boolean isCredentialsNonExpired() {
		return true;
	}

	@Override
	public boolean isEnabled() {
		return true;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getOriginalName() {
		return originalName;
	}

	public void setOriginalName(String originalName) {
		this.originalName = originalName;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

}
