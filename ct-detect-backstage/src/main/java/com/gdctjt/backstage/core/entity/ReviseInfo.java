package com.gdctjt.backstage.core.entity;

import com.gdctjt.backstage.reviseconfig.reviserecord.ReviseRecord;

import java.io.Serializable;

import lombok.Data;

/**
 * 修订信息.
 * @author liyuci
 * @date 2022-03-20 09:19:57
 */
@Data
@SuppressWarnings("serial")
public class ReviseInfo implements Serializable
{
	/**
	 * 修订记录.
	 */
	private ReviseRecord reviseRecord;
}
