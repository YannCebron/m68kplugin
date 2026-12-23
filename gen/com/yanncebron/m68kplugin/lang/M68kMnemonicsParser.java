/*
 * Copyright 2026 The Authors
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.yanncebron.m68kplugin.lang;

import com.intellij.lang.PsiBuilder;
import com.intellij.lang.PsiBuilder.Marker;
import static com.yanncebron.m68kplugin.lang.psi.M68kTypes.*;
import static com.yanncebron.m68kplugin.lang.M68kParserUtil.*;
import static com.yanncebron.m68kplugin.lang.M68kParser.*;
import static com.yanncebron.m68kplugin.lang.psi.M68kTokenTypes.*;

@SuppressWarnings({"SimplifiableIfStatement", "UnusedAssignment"})
public class M68kMnemonicsParser {

  /* ********************************************************** */
  // ABCD bcd_tail
  public static boolean abcd_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "abcd_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", ABCD)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, ABCD_INSTRUCTION, "<instruction>");
    r = consumeToken(b, ABCD);
    p = r; // pin = 1
    r = r && bcd_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // ADD add_sub_tail
  public static boolean add_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", ADD)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, ADD_INSTRUCTION, "<instruction>");
    r = consumeToken(b, ADD);
    p = r; // pin = 1
    r = r && add_sub_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // add_instruction |
  //                                  addq_instruction |
  //                                  sub_instruction |
  //                                  subq_instruction |
  //                                  adda_instruction |
  //                                  addi_instruction |
  //                                  suba_instruction |
  //                                  subi_instruction |
  //                                  addx_instruction |
  //                                  subx_instruction
  static boolean add_sub_instructions(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_sub_instructions")) return false;
    boolean r;
    r = add_instruction(b, l + 1);
    if (!r) r = addq_instruction(b, l + 1);
    if (!r) r = sub_instruction(b, l + 1);
    if (!r) r = subq_instruction(b, l + 1);
    if (!r) r = adda_instruction(b, l + 1);
    if (!r) r = addi_instruction(b, l + 1);
    if (!r) r = suba_instruction(b, l + 1);
    if (!r) r = subi_instruction(b, l + 1);
    if (!r) r = addx_instruction(b, l + 1);
    if (!r) r = subx_instruction(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // add_sub_q_tail_quick_ard | add_sub_q_tail_quick_alterable_data
  static boolean add_sub_q_tail(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_sub_q_tail")) return false;
    boolean r;
    r = add_sub_q_tail_quick_ard(b, l + 1);
    if (!r) r = add_sub_q_tail_quick_alterable_data(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // data_size_all?       adm_quick COMMA operand_alterable_data
  static boolean add_sub_q_tail_quick_alterable_data(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_sub_q_tail_quick_alterable_data")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = add_sub_q_tail_quick_alterable_data_0(b, l + 1);
    r = r && adm_quick(b, l + 1);
    r = r && consumeToken(b, COMMA);
    r = r && operand_alterable_data(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // data_size_all?
  private static boolean add_sub_q_tail_quick_alterable_data_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_sub_q_tail_quick_alterable_data_0")) return false;
    data_size_all(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // data_size_word_long? adm_quick COMMA adm_ard
  static boolean add_sub_q_tail_quick_ard(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_sub_q_tail_quick_ard")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = add_sub_q_tail_quick_ard_0(b, l + 1);
    r = r && adm_quick(b, l + 1);
    r = r && consumeToken(b, COMMA);
    r = r && adm_ard(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // data_size_word_long?
  private static boolean add_sub_q_tail_quick_ard_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_sub_q_tail_quick_ard_0")) return false;
    data_size_word_long(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // add_sub_tail_data_drd |
  //                            add_sub_tail_ard_drd |
  //                            add_sub_tail_drd_alterable_memory |
  //                            add_sub_tail_all_ard |
  //                            tail_data_size_all___imm_alterable_data
  static boolean add_sub_tail(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_sub_tail")) return false;
    boolean r;
    r = add_sub_tail_data_drd(b, l + 1);
    if (!r) r = add_sub_tail_ard_drd(b, l + 1);
    if (!r) r = add_sub_tail_drd_alterable_memory(b, l + 1);
    if (!r) r = add_sub_tail_all_ard(b, l + 1);
    if (!r) r = tail_data_size_all___imm_alterable_data(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // data_size_word_long? operand_all COMMA adm_ard
  static boolean add_sub_tail_all_ard(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_sub_tail_all_ard")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = add_sub_tail_all_ard_0(b, l + 1);
    r = r && operand_all(b, l + 1);
    r = r && consumeToken(b, COMMA);
    r = r && adm_ard(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // data_size_word_long?
  private static boolean add_sub_tail_all_ard_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_sub_tail_all_ard_0")) return false;
    data_size_word_long(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // data_size_word_long? adm_ard COMMA adm_drd
  static boolean add_sub_tail_ard_drd(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_sub_tail_ard_drd")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = add_sub_tail_ard_drd_0(b, l + 1);
    r = r && adm_ard(b, l + 1);
    r = r && consumeToken(b, COMMA);
    r = r && adm_drd(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // data_size_word_long?
  private static boolean add_sub_tail_ard_drd_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_sub_tail_ard_drd_0")) return false;
    data_size_word_long(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // data_size_all?       operand_data COMMA adm_drd
  static boolean add_sub_tail_data_drd(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_sub_tail_data_drd")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = add_sub_tail_data_drd_0(b, l + 1);
    r = r && operand_data(b, l + 1);
    r = r && consumeToken(b, COMMA);
    r = r && adm_drd(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // data_size_all?
  private static boolean add_sub_tail_data_drd_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_sub_tail_data_drd_0")) return false;
    data_size_all(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // data_size_all?       adm_drd COMMA operand_alterable_memory
  static boolean add_sub_tail_drd_alterable_memory(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_sub_tail_drd_alterable_memory")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = add_sub_tail_drd_alterable_memory_0(b, l + 1);
    r = r && adm_drd(b, l + 1);
    r = r && consumeToken(b, COMMA);
    r = r && operand_alterable_memory(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // data_size_all?
  private static boolean add_sub_tail_drd_alterable_memory_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_sub_tail_drd_alterable_memory_0")) return false;
    data_size_all(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // data_size_all?
  //                            (
  //                              add_sub_x_tail_drd_drd |
  //                              add_sub_x_tail_apd_apd
  //                            )
  static boolean add_sub_x_tail(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_sub_x_tail")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = add_sub_x_tail_0(b, l + 1);
    r = r && add_sub_x_tail_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // data_size_all?
  private static boolean add_sub_x_tail_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_sub_x_tail_0")) return false;
    data_size_all(b, l + 1);
    return true;
  }

  // add_sub_x_tail_drd_drd |
  //                              add_sub_x_tail_apd_apd
  private static boolean add_sub_x_tail_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_sub_x_tail_1")) return false;
    boolean r;
    r = add_sub_x_tail_drd_drd(b, l + 1);
    if (!r) r = add_sub_x_tail_apd_apd(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // adm_apd COMMA adm_apd
  static boolean add_sub_x_tail_apd_apd(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_sub_x_tail_apd_apd")) return false;
    if (!nextTokenIs(b, MINUS)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_);
    r = adm_apd(b, l + 1);
    p = r; // pin = 1
    r = r && report_error_(b, consumeToken(b, COMMA));
    r = p && adm_apd(b, l + 1) && r;
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // adm_drd COMMA adm_drd
  static boolean add_sub_x_tail_drd_drd(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_sub_x_tail_drd_drd")) return false;
    if (!nextTokenIs(b, DATA_REGISTER)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_);
    r = adm_drd(b, l + 1);
    p = r; // pin = 1
    r = r && report_error_(b, consumeToken(b, COMMA));
    r = p && adm_drd(b, l + 1) && r;
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // ADDA tail_data_size_word_long___all__ard
  public static boolean adda_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "adda_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", ADDA)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, ADDA_INSTRUCTION, "<instruction>");
    r = consumeToken(b, ADDA);
    p = r; // pin = 1
    r = r && tail_data_size_word_long___all__ard(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // ADDI tail_data_size_all___imm_alterable_data
  public static boolean addi_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "addi_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", ADDI)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, ADDI_INSTRUCTION, "<instruction>");
    r = consumeToken(b, ADDI);
    p = r; // pin = 1
    r = r && tail_data_size_all___imm_alterable_data(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // ADDQ add_sub_q_tail
  public static boolean addq_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "addq_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", ADDQ)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, ADDQ_INSTRUCTION, "<instruction>");
    r = consumeToken(b, ADDQ);
    p = r; // pin = 1
    r = r && add_sub_q_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // ADDX add_sub_x_tail
  public static boolean addx_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "addx_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", ADDX)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, ADDX_INSTRUCTION, "<instruction>");
    r = consumeToken(b, ADDX);
    p = r; // pin = 1
    r = r && add_sub_x_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // AND bool_tail
  public static boolean and_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "and_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", AND)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, AND_INSTRUCTION, "<instruction>");
    r = consumeToken(b, AND);
    p = r; // pin = 1
    r = r && bool_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // ANDI bool_i_tail
  public static boolean andi_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "andi_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", ANDI)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, ANDI_INSTRUCTION, "<instruction>");
    r = consumeToken(b, ANDI);
    p = r; // pin = 1
    r = r && bool_i_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // ASL shift_tail
  public static boolean asl_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "asl_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", ASL)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, ASL_INSTRUCTION, "<instruction>");
    r = consumeToken(b, ASL);
    p = r; // pin = 1
    r = r && shift_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // ASR shift_tail
  public static boolean asr_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "asr_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", ASR)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, ASR_INSTRUCTION, "<instruction>");
    r = consumeToken(b, ASR);
    p = r; // pin = 1
    r = r && shift_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // beq_instruction |
  //                              bra_instruction |
  //                              bne_instruction |
  //                              bmi_instruction |
  //                              bpl_instruction |
  //                              ble_instruction |
  //                              blt_instruction |
  //                              bge_instruction |
  //                              bgt_instruction |
  //                              blo_instruction |
  //                              bhs_instruction |
  //                              bls_instruction |
  //                              bhi_instruction |
  //                              bcc_instruction |
  //                              bcs_instruction |
  //                              bvs_instruction |
  //                              bvc_instruction
  static boolean bCC_instructions(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bCC_instructions")) return false;
    boolean r;
    r = beq_instruction(b, l + 1);
    if (!r) r = bra_instruction(b, l + 1);
    if (!r) r = bne_instruction(b, l + 1);
    if (!r) r = bmi_instruction(b, l + 1);
    if (!r) r = bpl_instruction(b, l + 1);
    if (!r) r = ble_instruction(b, l + 1);
    if (!r) r = blt_instruction(b, l + 1);
    if (!r) r = bge_instruction(b, l + 1);
    if (!r) r = bgt_instruction(b, l + 1);
    if (!r) r = blo_instruction(b, l + 1);
    if (!r) r = bhs_instruction(b, l + 1);
    if (!r) r = bls_instruction(b, l + 1);
    if (!r) r = bhi_instruction(b, l + 1);
    if (!r) r = bcc_instruction(b, l + 1);
    if (!r) r = bcs_instruction(b, l + 1);
    if (!r) r = bvs_instruction(b, l + 1);
    if (!r) r = bvc_instruction(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // data_size_all_single? adm_abs
  static boolean bCC_tail(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bCC_tail")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = bCC_tail_0(b, l + 1);
    r = r && adm_abs(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // data_size_all_single?
  private static boolean bCC_tail_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bCC_tail_0")) return false;
    data_size_all_single(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // BCC bCC_tail
  public static boolean bcc_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bcc_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", BCC)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, BCC_INSTRUCTION, "<instruction>");
    r = consumeToken(b, BCC);
    p = r; // pin = 1
    r = r && bCC_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // nbcd_instruction |
  //                              abcd_instruction |
  //                              sbcd_instruction
  static boolean bcd_instructions(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bcd_instructions")) return false;
    boolean r;
    r = nbcd_instruction(b, l + 1);
    if (!r) r = abcd_instruction(b, l + 1);
    if (!r) r = sbcd_instruction(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // data_size_byte?
  //                      (
  //                        bcd_tail_drd | bcd_tail_apd
  //                      )
  static boolean bcd_tail(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bcd_tail")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = bcd_tail_0(b, l + 1);
    r = r && bcd_tail_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // data_size_byte?
  private static boolean bcd_tail_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bcd_tail_0")) return false;
    data_size_byte(b, l + 1);
    return true;
  }

  // bcd_tail_drd | bcd_tail_apd
  private static boolean bcd_tail_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bcd_tail_1")) return false;
    boolean r;
    r = bcd_tail_drd(b, l + 1);
    if (!r) r = bcd_tail_apd(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // adm_apd COMMA adm_apd
  static boolean bcd_tail_apd(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bcd_tail_apd")) return false;
    if (!nextTokenIs(b, MINUS)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_);
    r = adm_apd(b, l + 1);
    p = r; // pin = 1
    r = r && report_error_(b, consumeToken(b, COMMA));
    r = p && adm_apd(b, l + 1) && r;
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // adm_drd COMMA adm_drd
  static boolean bcd_tail_drd(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bcd_tail_drd")) return false;
    if (!nextTokenIs(b, DATA_REGISTER)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_);
    r = adm_drd(b, l + 1);
    p = r; // pin = 1
    r = r && report_error_(b, consumeToken(b, COMMA));
    r = p && adm_drd(b, l + 1) && r;
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // BCHG bit_tail
  public static boolean bchg_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bchg_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", BCHG)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, BCHG_INSTRUCTION, "<instruction>");
    r = consumeToken(b, BCHG);
    p = r; // pin = 1
    r = r && bit_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // BCLR bit_tail
  public static boolean bclr_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bclr_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", BCLR)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, BCLR_INSTRUCTION, "<instruction>");
    r = consumeToken(b, BCLR);
    p = r; // pin = 1
    r = r && bit_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // BCS bCC_tail
  public static boolean bcs_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bcs_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", BCS)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, BCS_INSTRUCTION, "<instruction>");
    r = consumeToken(b, BCS);
    p = r; // pin = 1
    r = r && bCC_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // BEQ bCC_tail
  public static boolean beq_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "beq_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", BEQ)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, BEQ_INSTRUCTION, "<instruction>");
    r = consumeToken(b, BEQ);
    p = r; // pin = 1
    r = r && bCC_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // BFCHG operand_bit_field_bd
  public static boolean bfchg_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bfchg_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", BFCHG)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, BFCHG_INSTRUCTION, "<instruction>");
    r = consumeToken(b, BFCHG);
    p = r; // pin = 1
    r = r && operand_bit_field_bd(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // BFCLR operand_bit_field_bd
  public static boolean bfclr_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bfclr_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", BFCLR)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, BFCLR_INSTRUCTION, "<instruction>");
    r = consumeToken(b, BFCLR);
    p = r; // pin = 1
    r = r && operand_bit_field_bd(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // BFEXTS operand_bit_field_bs COMMA adm_drd
  public static boolean bfexts_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bfexts_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", BFEXTS)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, BFEXTS_INSTRUCTION, "<instruction>");
    r = consumeToken(b, BFEXTS);
    p = r; // pin = 1
    r = r && report_error_(b, operand_bit_field_bs(b, l + 1));
    r = p && report_error_(b, consumeToken(b, COMMA)) && r;
    r = p && adm_drd(b, l + 1) && r;
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // BFEXTU operand_bit_field_bs COMMA adm_drd
  public static boolean bfextu_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bfextu_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", BFEXTU)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, BFEXTU_INSTRUCTION, "<instruction>");
    r = consumeToken(b, BFEXTU);
    p = r; // pin = 1
    r = r && report_error_(b, operand_bit_field_bs(b, l + 1));
    r = p && report_error_(b, consumeToken(b, COMMA)) && r;
    r = p && adm_drd(b, l + 1) && r;
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // BFFFO operand_bit_field_bs COMMA adm_drd
  public static boolean bfffo_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bfffo_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", BFFFO)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, BFFFO_INSTRUCTION, "<instruction>");
    r = consumeToken(b, BFFFO);
    p = r; // pin = 1
    r = r && report_error_(b, operand_bit_field_bs(b, l + 1));
    r = p && report_error_(b, consumeToken(b, COMMA)) && r;
    r = p && adm_drd(b, l + 1) && r;
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // BFINS adm_drd COMMA operand_bit_field_bd
  public static boolean bfins_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bfins_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", BFINS)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, BFINS_INSTRUCTION, "<instruction>");
    r = consumeToken(b, BFINS);
    p = r; // pin = 1
    r = r && report_error_(b, adm_drd(b, l + 1));
    r = p && report_error_(b, consumeToken(b, COMMA)) && r;
    r = p && operand_bit_field_bd(b, l + 1) && r;
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // BFSET operand_bit_field_bd
  public static boolean bfset_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bfset_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", BFSET)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, BFSET_INSTRUCTION, "<instruction>");
    r = consumeToken(b, BFSET);
    p = r; // pin = 1
    r = r && operand_bit_field_bd(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // BFTST operand_bit_field_bs
  public static boolean bftst_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bftst_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", BFTST)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, BFTST_INSTRUCTION, "<instruction>");
    r = consumeToken(b, BFTST);
    p = r; // pin = 1
    r = r && operand_bit_field_bs(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // BGE bCC_tail
  public static boolean bge_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bge_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", BGE)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, BGE_INSTRUCTION, "<instruction>");
    r = consumeToken(b, BGE);
    p = r; // pin = 1
    r = r && bCC_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // BGND
  public static boolean bgnd_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bgnd_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", BGND)) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, BGND_INSTRUCTION, "<instruction>");
    r = consumeToken(b, BGND);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  /* ********************************************************** */
  // BGT bCC_tail
  public static boolean bgt_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bgt_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", BGT)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, BGT_INSTRUCTION, "<instruction>");
    r = consumeToken(b, BGT);
    p = r; // pin = 1
    r = r && bCC_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // BHI bCC_tail
  public static boolean bhi_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bhi_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", BHI)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, BHI_INSTRUCTION, "<instruction>");
    r = consumeToken(b, BHI);
    p = r; // pin = 1
    r = r && bCC_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // BHS bCC_tail
  public static boolean bhs_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bhs_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", BHS)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, BHS_INSTRUCTION, "<instruction>");
    r = consumeToken(b, BHS);
    p = r; // pin = 1
    r = r && bCC_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // expression | adm_drd
  public static boolean bit_field_component(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bit_field_component")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, BIT_FIELD_COMPONENT, "<bit field component>");
    r = M68kExpressionParser.expression(b, l + 1, -1);
    if (!r) r = adm_drd(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  /* ********************************************************** */
  // L_BRACE bit_field_component COLON bit_field_component R_BRACE
  public static boolean bit_field_specifier(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bit_field_specifier")) return false;
    if (!nextTokenIs(b, L_BRACE)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, L_BRACE);
    r = r && bit_field_component(b, l + 1);
    r = r && consumeToken(b, COLON);
    r = r && bit_field_component(b, l + 1);
    r = r && consumeToken(b, R_BRACE);
    exit_section_(b, m, BIT_FIELD_SPECIFIER, r);
    return r;
  }

  /* ********************************************************** */
  // btst_instruction |
  //                                           bset_instruction |
  //                                           bclr_instruction |
  //                                           bchg_instruction
  static boolean bit_manipulation_instructions(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bit_manipulation_instructions")) return false;
    boolean r;
    r = btst_instruction(b, l + 1);
    if (!r) r = bset_instruction(b, l + 1);
    if (!r) r = bclr_instruction(b, l + 1);
    if (!r) r = bchg_instruction(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // bit_tail_drd_drd | bit_tail_drd_alterable_memory | bit_tail_quick_drd | bit_tail_quick_alterable_memory
  static boolean bit_tail(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bit_tail")) return false;
    boolean r;
    r = bit_tail_drd_drd(b, l + 1);
    if (!r) r = bit_tail_drd_alterable_memory(b, l + 1);
    if (!r) r = bit_tail_quick_drd(b, l + 1);
    if (!r) r = bit_tail_quick_alterable_memory(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // data_size_byte? adm_drd   COMMA operand_alterable_memory
  static boolean bit_tail_drd_alterable_memory(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bit_tail_drd_alterable_memory")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = bit_tail_drd_alterable_memory_0(b, l + 1);
    r = r && adm_drd(b, l + 1);
    r = r && consumeToken(b, COMMA);
    r = r && operand_alterable_memory(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // data_size_byte?
  private static boolean bit_tail_drd_alterable_memory_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bit_tail_drd_alterable_memory_0")) return false;
    data_size_byte(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // data_size_long? adm_drd   COMMA adm_drd
  static boolean bit_tail_drd_drd(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bit_tail_drd_drd")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = bit_tail_drd_drd_0(b, l + 1);
    r = r && adm_drd(b, l + 1);
    r = r && consumeToken(b, COMMA);
    r = r && adm_drd(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // data_size_long?
  private static boolean bit_tail_drd_drd_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bit_tail_drd_drd_0")) return false;
    data_size_long(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // data_size_byte? adm_quick COMMA operand_alterable_memory
  static boolean bit_tail_quick_alterable_memory(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bit_tail_quick_alterable_memory")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = bit_tail_quick_alterable_memory_0(b, l + 1);
    r = r && adm_quick(b, l + 1);
    r = r && consumeToken(b, COMMA);
    r = r && operand_alterable_memory(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // data_size_byte?
  private static boolean bit_tail_quick_alterable_memory_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bit_tail_quick_alterable_memory_0")) return false;
    data_size_byte(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // data_size_long? adm_quick COMMA adm_drd
  static boolean bit_tail_quick_drd(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bit_tail_quick_drd")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = bit_tail_quick_drd_0(b, l + 1);
    r = r && adm_quick(b, l + 1);
    r = r && consumeToken(b, COMMA);
    r = r && adm_drd(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // data_size_long?
  private static boolean bit_tail_quick_drd_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bit_tail_quick_drd_0")) return false;
    data_size_long(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // BKPT adm_quick
  public static boolean bkpt_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bkpt_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", BKPT)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, BKPT_INSTRUCTION, "<instruction>");
    r = consumeToken(b, BKPT);
    p = r; // pin = 1
    r = r && adm_quick(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // BLE bCC_tail
  public static boolean ble_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "ble_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", BLE)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, BLE_INSTRUCTION, "<instruction>");
    r = consumeToken(b, BLE);
    p = r; // pin = 1
    r = r && bCC_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // BLO bCC_tail
  public static boolean blo_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "blo_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", BLO)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, BLO_INSTRUCTION, "<instruction>");
    r = consumeToken(b, BLO);
    p = r; // pin = 1
    r = r && bCC_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // BLS bCC_tail
  public static boolean bls_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bls_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", BLS)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, BLS_INSTRUCTION, "<instruction>");
    r = consumeToken(b, BLS);
    p = r; // pin = 1
    r = r && bCC_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // BLT bCC_tail
  public static boolean blt_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "blt_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", BLT)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, BLT_INSTRUCTION, "<instruction>");
    r = consumeToken(b, BLT);
    p = r; // pin = 1
    r = r && bCC_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // BMI bCC_tail
  public static boolean bmi_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bmi_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", BMI)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, BMI_INSTRUCTION, "<instruction>");
    r = consumeToken(b, BMI);
    p = r; // pin = 1
    r = r && bCC_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // BNE bCC_tail
  public static boolean bne_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bne_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", BNE)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, BNE_INSTRUCTION, "<instruction>");
    r = consumeToken(b, BNE);
    p = r; // pin = 1
    r = r && bCC_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // bool_tail_imm_drd |
  //                           bool_tail_imm_ccr |
  //                           bool_tail_imm_sr |
  //                           tail_data_size_all___imm_alterable_data
  static boolean bool_i_tail(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bool_i_tail")) return false;
    boolean r;
    r = bool_tail_imm_drd(b, l + 1);
    if (!r) r = bool_tail_imm_ccr(b, l + 1);
    if (!r) r = bool_tail_imm_sr(b, l + 1);
    if (!r) r = tail_data_size_all___imm_alterable_data(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // bool_tail_data_drd |
  //                         bool_tail_drd_alterable_memory |
  //                         bool_tail_imm_ccr |
  //                         bool_tail_imm_sr |
  //                         tail_data_size_all___imm_alterable_data
  static boolean bool_tail(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bool_tail")) return false;
    boolean r;
    r = bool_tail_data_drd(b, l + 1);
    if (!r) r = bool_tail_drd_alterable_memory(b, l + 1);
    if (!r) r = bool_tail_imm_ccr(b, l + 1);
    if (!r) r = bool_tail_imm_sr(b, l + 1);
    if (!r) r = tail_data_size_all___imm_alterable_data(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // data_size_all?  operand_data COMMA adm_drd
  static boolean bool_tail_data_drd(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bool_tail_data_drd")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = bool_tail_data_drd_0(b, l + 1);
    r = r && operand_data(b, l + 1);
    r = r && consumeToken(b, COMMA);
    r = r && adm_drd(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // data_size_all?
  private static boolean bool_tail_data_drd_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bool_tail_data_drd_0")) return false;
    data_size_all(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // data_size_all?  adm_drd COMMA operand_alterable_memory
  static boolean bool_tail_drd_alterable_memory(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bool_tail_drd_alterable_memory")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = bool_tail_drd_alterable_memory_0(b, l + 1);
    r = r && adm_drd(b, l + 1);
    r = r && consumeToken(b, COMMA);
    r = r && operand_alterable_memory(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // data_size_all?
  private static boolean bool_tail_drd_alterable_memory_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bool_tail_drd_alterable_memory_0")) return false;
    data_size_all(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // data_size_byte? adm_imm COMMA adm_ccr
  static boolean bool_tail_imm_ccr(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bool_tail_imm_ccr")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = bool_tail_imm_ccr_0(b, l + 1);
    r = r && adm_imm(b, l + 1);
    r = r && consumeToken(b, COMMA);
    r = r && adm_ccr(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // data_size_byte?
  private static boolean bool_tail_imm_ccr_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bool_tail_imm_ccr_0")) return false;
    data_size_byte(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // data_size_all?  adm_imm COMMA adm_drd
  static boolean bool_tail_imm_drd(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bool_tail_imm_drd")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = bool_tail_imm_drd_0(b, l + 1);
    r = r && adm_imm(b, l + 1);
    r = r && consumeToken(b, COMMA);
    r = r && adm_drd(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // data_size_all?
  private static boolean bool_tail_imm_drd_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bool_tail_imm_drd_0")) return false;
    data_size_all(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // data_size_word? adm_imm COMMA adm_sr
  static boolean bool_tail_imm_sr(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bool_tail_imm_sr")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = bool_tail_imm_sr_0(b, l + 1);
    r = r && adm_imm(b, l + 1);
    r = r && consumeToken(b, COMMA);
    r = r && adm_sr(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // data_size_word?
  private static boolean bool_tail_imm_sr_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bool_tail_imm_sr_0")) return false;
    data_size_word(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // BPL bCC_tail
  public static boolean bpl_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bpl_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", BPL)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, BPL_INSTRUCTION, "<instruction>");
    r = consumeToken(b, BPL);
    p = r; // pin = 1
    r = r && bCC_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // BRA bCC_tail
  public static boolean bra_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bra_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", BRA)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, BRA_INSTRUCTION, "<instruction>");
    r = consumeToken(b, BRA);
    p = r; // pin = 1
    r = r && bCC_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // BSET bit_tail
  public static boolean bset_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bset_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", BSET)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, BSET_INSTRUCTION, "<instruction>");
    r = consumeToken(b, BSET);
    p = r; // pin = 1
    r = r && bit_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // BSR data_size_all_single? adm_abs
  public static boolean bsr_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bsr_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", BSR)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, BSR_INSTRUCTION, "<instruction>");
    r = consumeToken(b, BSR);
    p = r; // pin = 1
    r = r && report_error_(b, bsr_instruction_1(b, l + 1));
    r = p && adm_abs(b, l + 1) && r;
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  // data_size_all_single?
  private static boolean bsr_instruction_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bsr_instruction_1")) return false;
    data_size_all_single(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // BTST (bit_tail_drd_drd | btst_tail_drd_memory | bit_tail_quick_drd| btst_tail_quick_memory)
  public static boolean btst_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "btst_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", BTST)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, BTST_INSTRUCTION, "<instruction>");
    r = consumeToken(b, BTST);
    p = r; // pin = 1
    r = r && btst_instruction_1(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  // bit_tail_drd_drd | btst_tail_drd_memory | bit_tail_quick_drd| btst_tail_quick_memory
  private static boolean btst_instruction_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "btst_instruction_1")) return false;
    boolean r;
    r = bit_tail_drd_drd(b, l + 1);
    if (!r) r = btst_tail_drd_memory(b, l + 1);
    if (!r) r = bit_tail_quick_drd(b, l + 1);
    if (!r) r = btst_tail_quick_memory(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // data_size_byte? adm_drd   COMMA operand_memory
  static boolean btst_tail_drd_memory(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "btst_tail_drd_memory")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = btst_tail_drd_memory_0(b, l + 1);
    r = r && adm_drd(b, l + 1);
    r = r && consumeToken(b, COMMA);
    r = r && operand_memory(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // data_size_byte?
  private static boolean btst_tail_drd_memory_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "btst_tail_drd_memory_0")) return false;
    data_size_byte(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // data_size_byte? adm_quick COMMA operand_memory_without_imm
  static boolean btst_tail_quick_memory(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "btst_tail_quick_memory")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = btst_tail_quick_memory_0(b, l + 1);
    r = r && adm_quick(b, l + 1);
    r = r && consumeToken(b, COMMA);
    r = r && operand_memory_without_imm(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // data_size_byte?
  private static boolean btst_tail_quick_memory_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "btst_tail_quick_memory_0")) return false;
    data_size_byte(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // BVC bCC_tail
  public static boolean bvc_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bvc_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", BVC)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, BVC_INSTRUCTION, "<instruction>");
    r = consumeToken(b, BVC);
    p = r; // pin = 1
    r = r && bCC_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // BVS bCC_tail
  public static boolean bvs_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "bvs_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", BVS)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, BVS_INSTRUCTION, "<instruction>");
    r = consumeToken(b, BVS);
    p = r; // pin = 1
    r = r && bCC_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // CALLM adm_quick COMMA operand_control
  public static boolean callm_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "callm_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", CALLM)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, CALLM_INSTRUCTION, "<instruction>");
    r = consumeToken(b, CALLM);
    p = r; // pin = 1
    r = r && report_error_(b, adm_quick(b, l + 1));
    r = p && report_error_(b, consumeToken(b, COMMA)) && r;
    r = p && operand_control(b, l + 1) && r;
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // CAS2 data_size_word_long? adm_double_drd COMMA adm_double_drd COMMA adm_double_register_indirect
  public static boolean cas2_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "cas2_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", CAS2)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, CAS_2_INSTRUCTION, "<instruction>");
    r = consumeToken(b, CAS2);
    p = r; // pin = 1
    r = r && report_error_(b, cas2_instruction_1(b, l + 1));
    r = p && report_error_(b, adm_double_drd(b, l + 1)) && r;
    r = p && report_error_(b, consumeToken(b, COMMA)) && r;
    r = p && report_error_(b, adm_double_drd(b, l + 1)) && r;
    r = p && report_error_(b, consumeToken(b, COMMA)) && r;
    r = p && adm_double_register_indirect(b, l + 1) && r;
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  // data_size_word_long?
  private static boolean cas2_instruction_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "cas2_instruction_1")) return false;
    data_size_word_long(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // CAS data_size_all? adm_drd COMMA adm_drd COMMA operand_alterable_memory
  public static boolean cas_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "cas_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", CAS)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, CAS_INSTRUCTION, "<instruction>");
    r = consumeToken(b, CAS);
    p = r; // pin = 1
    r = r && report_error_(b, cas_instruction_1(b, l + 1));
    r = p && report_error_(b, adm_drd(b, l + 1)) && r;
    r = p && report_error_(b, consumeToken(b, COMMA)) && r;
    r = p && report_error_(b, adm_drd(b, l + 1)) && r;
    r = p && report_error_(b, consumeToken(b, COMMA)) && r;
    r = p && operand_alterable_memory(b, l + 1) && r;
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  // data_size_all?
  private static boolean cas_instruction_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "cas_instruction_1")) return false;
    data_size_all(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // CHK2 data_size_all? operand_control COMMA adm_rrd
  public static boolean chk2_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "chk2_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", CHK2)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, CHK_2_INSTRUCTION, "<instruction>");
    r = consumeToken(b, CHK2);
    p = r; // pin = 1
    r = r && report_error_(b, chk2_instruction_1(b, l + 1));
    r = p && report_error_(b, operand_control(b, l + 1)) && r;
    r = p && report_error_(b, consumeToken(b, COMMA)) && r;
    r = p && adm_rrd(b, l + 1) && r;
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  // data_size_all?
  private static boolean chk2_instruction_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "chk2_instruction_1")) return false;
    data_size_all(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // CHK data_size_word_long? operand_data COMMA adm_drd
  public static boolean chk_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "chk_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", CHK)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, CHK_INSTRUCTION, "<instruction>");
    r = consumeToken(b, CHK);
    p = r; // pin = 1
    r = r && report_error_(b, chk_instruction_1(b, l + 1));
    r = p && report_error_(b, operand_data(b, l + 1)) && r;
    r = p && report_error_(b, consumeToken(b, COMMA)) && r;
    r = p && adm_drd(b, l + 1) && r;
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  // data_size_word_long?
  private static boolean chk_instruction_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "chk_instruction_1")) return false;
    data_size_word_long(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // CLR tail_data_size_all___alterable_data
  public static boolean clr_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "clr_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", CLR)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, CLR_INSTRUCTION, "<instruction>");
    r = consumeToken(b, CLR);
    p = r; // pin = 1
    r = r && tail_data_size_all___alterable_data(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // CMP2 data_size_all? operand_control COMMA adm_rrd
  public static boolean cmp2_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "cmp2_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", CMP2)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, CMP_2_INSTRUCTION, "<instruction>");
    r = consumeToken(b, CMP2);
    p = r; // pin = 1
    r = r && report_error_(b, cmp2_instruction_1(b, l + 1));
    r = p && report_error_(b, operand_control(b, l + 1)) && r;
    r = p && report_error_(b, consumeToken(b, COMMA)) && r;
    r = p && adm_rrd(b, l + 1) && r;
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  // data_size_all?
  private static boolean cmp2_instruction_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "cmp2_instruction_1")) return false;
    data_size_all(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // CMP
  //                     (
  //                       cmp_tail_ard_drd |
  //                       cmp_tail_data_drd |
  //                       cmp_tail_immediate_data_not_immediate |
  //                       cmp_tail_imm_alterable_data |
  //                       cmp_tail_api_api |
  //                       tail_data_size_word_long___all__ard
  //                     )
  public static boolean cmp_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "cmp_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", CMP)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, CMP_INSTRUCTION, "<instruction>");
    r = consumeToken(b, CMP);
    p = r; // pin = 1
    r = r && cmp_instruction_1(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  // cmp_tail_ard_drd |
  //                       cmp_tail_data_drd |
  //                       cmp_tail_immediate_data_not_immediate |
  //                       cmp_tail_imm_alterable_data |
  //                       cmp_tail_api_api |
  //                       tail_data_size_word_long___all__ard
  private static boolean cmp_instruction_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "cmp_instruction_1")) return false;
    boolean r;
    r = cmp_tail_ard_drd(b, l + 1);
    if (!r) r = cmp_tail_data_drd(b, l + 1);
    if (!r) r = cmp_tail_immediate_data_not_immediate(b, l + 1);
    if (!r) r = cmp_tail_imm_alterable_data(b, l + 1);
    if (!r) r = cmp_tail_api_api(b, l + 1);
    if (!r) r = tail_data_size_word_long___all__ard(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // cmp_instruction |
  //                              cmpi_instruction |
  //                              cmpa_instruction |
  //                              cmpm_instruction
  static boolean cmp_instructions(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "cmp_instructions")) return false;
    boolean r;
    r = cmp_instruction(b, l + 1);
    if (!r) r = cmpi_instruction(b, l + 1);
    if (!r) r = cmpa_instruction(b, l + 1);
    if (!r) r = cmpm_instruction(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // data_size_all? adm_api COMMA adm_api
  static boolean cmp_tail_api_api(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "cmp_tail_api_api")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = cmp_tail_api_api_0(b, l + 1);
    r = r && adm_api(b, l + 1);
    r = r && consumeToken(b, COMMA);
    r = r && adm_api(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // data_size_all?
  private static boolean cmp_tail_api_api_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "cmp_tail_api_api_0")) return false;
    data_size_all(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // data_size_word_long? adm_ard COMMA adm_drd
  static boolean cmp_tail_ard_drd(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "cmp_tail_ard_drd")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = cmp_tail_ard_drd_0(b, l + 1);
    r = r && adm_ard(b, l + 1);
    r = r && consumeToken(b, COMMA);
    r = r && adm_drd(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // data_size_word_long?
  private static boolean cmp_tail_ard_drd_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "cmp_tail_ard_drd_0")) return false;
    data_size_word_long(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // data_size_all? operand_data COMMA adm_drd
  static boolean cmp_tail_data_drd(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "cmp_tail_data_drd")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = cmp_tail_data_drd_0(b, l + 1);
    r = r && operand_data(b, l + 1);
    r = r && consumeToken(b, COMMA);
    r = r && adm_drd(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // data_size_all?
  private static boolean cmp_tail_data_drd_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "cmp_tail_data_drd_0")) return false;
    data_size_all(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // data_size_all? adm_imm COMMA operand_alterable_data
  static boolean cmp_tail_imm_alterable_data(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "cmp_tail_imm_alterable_data")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = cmp_tail_imm_alterable_data_0(b, l + 1);
    r = r && adm_imm(b, l + 1);
    r = r && consumeToken(b, COMMA);
    r = r && operand_alterable_data(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // data_size_all?
  private static boolean cmp_tail_imm_alterable_data_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "cmp_tail_imm_alterable_data_0")) return false;
    data_size_all(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // data_size_all? adm_imm COMMA operand_data_without_immediate
  static boolean cmp_tail_immediate_data_not_immediate(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "cmp_tail_immediate_data_not_immediate")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = cmp_tail_immediate_data_not_immediate_0(b, l + 1);
    r = r && adm_imm(b, l + 1);
    r = r && consumeToken(b, COMMA);
    r = r && operand_data_without_immediate(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // data_size_all?
  private static boolean cmp_tail_immediate_data_not_immediate_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "cmp_tail_immediate_data_not_immediate_0")) return false;
    data_size_all(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // CMPA tail_data_size_word_long___all__ard
  public static boolean cmpa_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "cmpa_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", CMPA)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, CMPA_INSTRUCTION, "<instruction>");
    r = consumeToken(b, CMPA);
    p = r; // pin = 1
    r = r && tail_data_size_word_long___all__ard(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // CMPI (cmp_tail_immediate_data_not_immediate | tail_data_size_all___imm_alterable_data)
  public static boolean cmpi_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "cmpi_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", CMPI)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, CMPI_INSTRUCTION, "<instruction>");
    r = consumeToken(b, CMPI);
    p = r; // pin = 1
    r = r && cmpi_instruction_1(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  // cmp_tail_immediate_data_not_immediate | tail_data_size_all___imm_alterable_data
  private static boolean cmpi_instruction_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "cmpi_instruction_1")) return false;
    boolean r;
    r = cmp_tail_immediate_data_not_immediate(b, l + 1);
    if (!r) r = tail_data_size_all___imm_alterable_data(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // CMPM data_size_all?
  //                      adm_api COMMA adm_api
  public static boolean cmpm_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "cmpm_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", CMPM)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, CMPM_INSTRUCTION, "<instruction>");
    r = consumeToken(b, CMPM);
    p = r; // pin = 1
    r = r && report_error_(b, cmpm_instruction_1(b, l + 1));
    r = p && report_error_(b, adm_api(b, l + 1)) && r;
    r = p && report_error_(b, consumeToken(b, COMMA)) && r;
    r = p && adm_api(b, l + 1) && r;
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  // data_size_all?
  private static boolean cmpm_instruction_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "cmpm_instruction_1")) return false;
    data_size_all(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // tbls_instruction |
  //                                tblsn_instruction |
  //                                tblu_instruction |
  //                                tblun_instruction |
  //                                lpstop_instruction |
  //                                bgnd_instruction
  static boolean cpu32_instructions(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "cpu32_instructions")) return false;
    boolean r;
    r = tbls_instruction(b, l + 1);
    if (!r) r = tblsn_instruction(b, l + 1);
    if (!r) r = tblu_instruction(b, l + 1);
    if (!r) r = tblun_instruction(b, l + 1);
    if (!r) r = lpstop_instruction(b, l + 1);
    if (!r) r = bgnd_instruction(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // lea_instruction |
  //                                        exg_instruction |
  //                                        pea_instruction |
  //                                        link_instruction |
  //                                        unlk_instruction
  static boolean data_movement_instructions(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "data_movement_instructions")) return false;
    boolean r;
    r = lea_instruction(b, l + 1);
    if (!r) r = exg_instruction(b, l + 1);
    if (!r) r = pea_instruction(b, l + 1);
    if (!r) r = link_instruction(b, l + 1);
    if (!r) r = unlk_instruction(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // dbra_instruction |
  //                               dbf_instruction |
  //                               dbeq_instruction |
  //                               dbne_instruction |
  //                               dbmi_instruction |
  //                               dble_instruction |
  //                               dbcs_instruction |
  //                               dbvs_instruction |
  //                               dbhi_instruction |
  //                               dbcc_instruction |
  //                               dbge_instruction |
  //                               dbgt_instruction |
  //                               dbhs_instruction |
  //                               dblo_instruction |
  //                               dbls_instruction |
  //                               dblt_instruction |
  //                               dbpl_instruction |
  //                               dbt_instruction |
  //                               dbvc_instruction
  static boolean dbCC_instructions(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "dbCC_instructions")) return false;
    boolean r;
    r = dbra_instruction(b, l + 1);
    if (!r) r = dbf_instruction(b, l + 1);
    if (!r) r = dbeq_instruction(b, l + 1);
    if (!r) r = dbne_instruction(b, l + 1);
    if (!r) r = dbmi_instruction(b, l + 1);
    if (!r) r = dble_instruction(b, l + 1);
    if (!r) r = dbcs_instruction(b, l + 1);
    if (!r) r = dbvs_instruction(b, l + 1);
    if (!r) r = dbhi_instruction(b, l + 1);
    if (!r) r = dbcc_instruction(b, l + 1);
    if (!r) r = dbge_instruction(b, l + 1);
    if (!r) r = dbgt_instruction(b, l + 1);
    if (!r) r = dbhs_instruction(b, l + 1);
    if (!r) r = dblo_instruction(b, l + 1);
    if (!r) r = dbls_instruction(b, l + 1);
    if (!r) r = dblt_instruction(b, l + 1);
    if (!r) r = dbpl_instruction(b, l + 1);
    if (!r) r = dbt_instruction(b, l + 1);
    if (!r) r = dbvc_instruction(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // data_size_word? adm_drd COMMA adm_abs
  static boolean dbCC_tail(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "dbCC_tail")) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_);
    r = dbCC_tail_0(b, l + 1);
    r = r && adm_drd(b, l + 1);
    p = r; // pin = 2
    r = r && report_error_(b, consumeToken(b, COMMA));
    r = p && adm_abs(b, l + 1) && r;
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  // data_size_word?
  private static boolean dbCC_tail_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "dbCC_tail_0")) return false;
    data_size_word(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // DBCC dbCC_tail
  public static boolean dbcc_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "dbcc_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", DBCC)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, DBCC_INSTRUCTION, "<instruction>");
    r = consumeToken(b, DBCC);
    p = r; // pin = 1
    r = r && dbCC_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // DBCS dbCC_tail
  public static boolean dbcs_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "dbcs_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", DBCS)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, DBCS_INSTRUCTION, "<instruction>");
    r = consumeToken(b, DBCS);
    p = r; // pin = 1
    r = r && dbCC_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // DBEQ dbCC_tail
  public static boolean dbeq_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "dbeq_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", DBEQ)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, DBEQ_INSTRUCTION, "<instruction>");
    r = consumeToken(b, DBEQ);
    p = r; // pin = 1
    r = r && dbCC_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // DBF  dbCC_tail
  public static boolean dbf_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "dbf_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", DBF)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, DBF_INSTRUCTION, "<instruction>");
    r = consumeToken(b, DBF);
    p = r; // pin = 1
    r = r && dbCC_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // DBGE dbCC_tail
  public static boolean dbge_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "dbge_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", DBGE)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, DBGE_INSTRUCTION, "<instruction>");
    r = consumeToken(b, DBGE);
    p = r; // pin = 1
    r = r && dbCC_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // DBGT dbCC_tail
  public static boolean dbgt_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "dbgt_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", DBGT)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, DBGT_INSTRUCTION, "<instruction>");
    r = consumeToken(b, DBGT);
    p = r; // pin = 1
    r = r && dbCC_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // DBHI dbCC_tail
  public static boolean dbhi_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "dbhi_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", DBHI)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, DBHI_INSTRUCTION, "<instruction>");
    r = consumeToken(b, DBHI);
    p = r; // pin = 1
    r = r && dbCC_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // DBHS dbCC_tail
  public static boolean dbhs_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "dbhs_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", DBHS)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, DBHS_INSTRUCTION, "<instruction>");
    r = consumeToken(b, DBHS);
    p = r; // pin = 1
    r = r && dbCC_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // DBLE dbCC_tail
  public static boolean dble_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "dble_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", DBLE)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, DBLE_INSTRUCTION, "<instruction>");
    r = consumeToken(b, DBLE);
    p = r; // pin = 1
    r = r && dbCC_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // DBLO dbCC_tail
  public static boolean dblo_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "dblo_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", DBLO)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, DBLO_INSTRUCTION, "<instruction>");
    r = consumeToken(b, DBLO);
    p = r; // pin = 1
    r = r && dbCC_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // DBLS dbCC_tail
  public static boolean dbls_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "dbls_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", DBLS)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, DBLS_INSTRUCTION, "<instruction>");
    r = consumeToken(b, DBLS);
    p = r; // pin = 1
    r = r && dbCC_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // DBLT dbCC_tail
  public static boolean dblt_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "dblt_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", DBLT)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, DBLT_INSTRUCTION, "<instruction>");
    r = consumeToken(b, DBLT);
    p = r; // pin = 1
    r = r && dbCC_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // DBMI dbCC_tail
  public static boolean dbmi_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "dbmi_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", DBMI)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, DBMI_INSTRUCTION, "<instruction>");
    r = consumeToken(b, DBMI);
    p = r; // pin = 1
    r = r && dbCC_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // DBNE dbCC_tail
  public static boolean dbne_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "dbne_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", DBNE)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, DBNE_INSTRUCTION, "<instruction>");
    r = consumeToken(b, DBNE);
    p = r; // pin = 1
    r = r && dbCC_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // DBPL dbCC_tail
  public static boolean dbpl_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "dbpl_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", DBPL)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, DBPL_INSTRUCTION, "<instruction>");
    r = consumeToken(b, DBPL);
    p = r; // pin = 1
    r = r && dbCC_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // DBRA dbCC_tail
  public static boolean dbra_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "dbra_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", DBRA)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, DBRA_INSTRUCTION, "<instruction>");
    r = consumeToken(b, DBRA);
    p = r; // pin = 1
    r = r && dbCC_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // DBT  dbCC_tail
  public static boolean dbt_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "dbt_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", DBT)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, DBT_INSTRUCTION, "<instruction>");
    r = consumeToken(b, DBT);
    p = r; // pin = 1
    r = r && dbCC_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // DBVC dbCC_tail
  public static boolean dbvc_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "dbvc_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", DBVC)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, DBVC_INSTRUCTION, "<instruction>");
    r = consumeToken(b, DBVC);
    p = r; // pin = 1
    r = r && dbCC_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // DBVS dbCC_tail
  public static boolean dbvs_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "dbvs_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", DBVS)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, DBVS_INSTRUCTION, "<instruction>");
    r = consumeToken(b, DBVS);
    p = r; // pin = 1
    r = r && dbCC_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // DIVS mul_div_tail
  public static boolean divs_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divs_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", DIVS)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, DIVS_INSTRUCTION, "<instruction>");
    r = consumeToken(b, DIVS);
    p = r; // pin = 1
    r = r && mul_div_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // data_size_long? operand_data COMMA (adm_double_drd | adm_drd)
  static boolean divsl_divul_tail(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divsl_divul_tail")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = divsl_divul_tail_0(b, l + 1);
    r = r && operand_data(b, l + 1);
    r = r && consumeToken(b, COMMA);
    r = r && divsl_divul_tail_3(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // data_size_long?
  private static boolean divsl_divul_tail_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divsl_divul_tail_0")) return false;
    data_size_long(b, l + 1);
    return true;
  }

  // adm_double_drd | adm_drd
  private static boolean divsl_divul_tail_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divsl_divul_tail_3")) return false;
    boolean r;
    r = adm_double_drd(b, l + 1);
    if (!r) r = adm_drd(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // DIVSL divsl_divul_tail
  public static boolean divsl_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divsl_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", DIVSL)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, DIVSL_INSTRUCTION, "<instruction>");
    r = consumeToken(b, DIVSL);
    p = r; // pin = 1
    r = r && divsl_divul_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // DIVU mul_div_tail
  public static boolean divu_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divu_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", DIVU)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, DIVU_INSTRUCTION, "<instruction>");
    r = consumeToken(b, DIVU);
    p = r; // pin = 1
    r = r && mul_div_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // DIVUL divsl_divul_tail
  public static boolean divul_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divul_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", DIVUL)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, DIVUL_INSTRUCTION, "<instruction>");
    r = consumeToken(b, DIVUL);
    p = r; // pin = 1
    r = r && divsl_divul_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // EOR eor_tail
  public static boolean eor_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "eor_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", EOR)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, EOR_INSTRUCTION, "<instruction>");
    r = consumeToken(b, EOR);
    p = r; // pin = 1
    r = r && eor_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // eor_tail_drd_alterable_data |
  //                        bool_tail_imm_drd |
  //                        bool_tail_imm_ccr |
  //                        bool_tail_imm_sr |
  //                        tail_data_size_all___imm_alterable_data
  static boolean eor_tail(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "eor_tail")) return false;
    boolean r;
    r = eor_tail_drd_alterable_data(b, l + 1);
    if (!r) r = bool_tail_imm_drd(b, l + 1);
    if (!r) r = bool_tail_imm_ccr(b, l + 1);
    if (!r) r = bool_tail_imm_sr(b, l + 1);
    if (!r) r = tail_data_size_all___imm_alterable_data(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // data_size_all? adm_drd COMMA operand_alterable_data
  static boolean eor_tail_drd_alterable_data(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "eor_tail_drd_alterable_data")) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_);
    r = eor_tail_drd_alterable_data_0(b, l + 1);
    r = r && adm_drd(b, l + 1);
    p = r; // pin = adm_drd
    r = r && report_error_(b, consumeToken(b, COMMA));
    r = p && operand_alterable_data(b, l + 1) && r;
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  // data_size_all?
  private static boolean eor_tail_drd_alterable_data_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "eor_tail_drd_alterable_data_0")) return false;
    data_size_all(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // EORI bool_i_tail
  public static boolean eori_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "eori_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", EORI)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, EORI_INSTRUCTION, "<instruction>");
    r = consumeToken(b, EORI);
    p = r; // pin = 1
    r = r && bool_i_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // EXG data_size_long? adm_rrd COMMA adm_rrd
  public static boolean exg_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "exg_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", EXG)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, EXG_INSTRUCTION, "<instruction>");
    r = consumeToken(b, EXG);
    p = r; // pin = 1
    r = r && report_error_(b, exg_instruction_1(b, l + 1));
    r = p && report_error_(b, adm_rrd(b, l + 1)) && r;
    r = p && report_error_(b, consumeToken(b, COMMA)) && r;
    r = p && adm_rrd(b, l + 1) && r;
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  // data_size_long?
  private static boolean exg_instruction_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "exg_instruction_1")) return false;
    data_size_long(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // EXT data_size_word_long? adm_drd
  public static boolean ext_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "ext_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", EXT)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, EXT_INSTRUCTION, "<instruction>");
    r = consumeToken(b, EXT);
    p = r; // pin = 1
    r = r && report_error_(b, ext_instruction_1(b, l + 1));
    r = p && adm_drd(b, l + 1) && r;
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  // data_size_word_long?
  private static boolean ext_instruction_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "ext_instruction_1")) return false;
    data_size_word_long(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // EXTB data_size_long? adm_drd
  public static boolean extb_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "extb_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", EXTB)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, EXTB_INSTRUCTION, "<instruction>");
    r = consumeToken(b, EXTB);
    p = r; // pin = 1
    r = r && report_error_(b, extb_instruction_1(b, l + 1));
    r = p && adm_drd(b, l + 1) && r;
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  // data_size_long?
  private static boolean extb_instruction_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "extb_instruction_1")) return false;
    data_size_long(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // ILLEGAL
  public static boolean illegal_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "illegal_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", ILLEGAL)) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, ILLEGAL_INSTRUCTION, "<instruction>");
    r = consumeToken(b, ILLEGAL);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  /* ********************************************************** */
  // JMP operand_control
  public static boolean jmp_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "jmp_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", JMP)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, JMP_INSTRUCTION, "<instruction>");
    r = consumeToken(b, JMP);
    p = r; // pin = 1
    r = r && operand_control(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // JSR operand_control
  public static boolean jsr_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "jsr_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", JSR)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, JSR_INSTRUCTION, "<instruction>");
    r = consumeToken(b, JSR);
    p = r; // pin = 1
    r = r && operand_control(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // bsr_instruction |
  //                               jsr_instruction |
  //                               rts_instruction |
  //                               jmp_instruction |
  //                               rte_instruction |
  //                               rtr_instruction |
  //                               rtd_instruction
  static boolean jump_instructions(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "jump_instructions")) return false;
    boolean r;
    r = bsr_instruction(b, l + 1);
    if (!r) r = jsr_instruction(b, l + 1);
    if (!r) r = rts_instruction(b, l + 1);
    if (!r) r = jmp_instruction(b, l + 1);
    if (!r) r = rte_instruction(b, l + 1);
    if (!r) r = rtr_instruction(b, l + 1);
    if (!r) r = rtd_instruction(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // LEA data_size_long? operand_control COMMA adm_ard
  public static boolean lea_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "lea_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", LEA)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, LEA_INSTRUCTION, "<instruction>");
    r = consumeToken(b, LEA);
    p = r; // pin = 1
    r = r && report_error_(b, lea_instruction_1(b, l + 1));
    r = p && report_error_(b, operand_control(b, l + 1)) && r;
    r = p && report_error_(b, consumeToken(b, COMMA)) && r;
    r = p && adm_ard(b, l + 1) && r;
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  // data_size_long?
  private static boolean lea_instruction_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "lea_instruction_1")) return false;
    data_size_long(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // LINK data_size_word_long? adm_ard COMMA adm_imm
  public static boolean link_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "link_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", LINK)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, LINK_INSTRUCTION, "<instruction>");
    r = consumeToken(b, LINK);
    p = r; // pin = 1
    r = r && report_error_(b, link_instruction_1(b, l + 1));
    r = p && report_error_(b, adm_ard(b, l + 1)) && r;
    r = p && report_error_(b, consumeToken(b, COMMA)) && r;
    r = p && adm_imm(b, l + 1) && r;
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  // data_size_word_long?
  private static boolean link_instruction_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "link_instruction_1")) return false;
    data_size_word_long(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // and_instruction |
  //                                            or_instruction |
  //                                            eor_instruction |
  //                                            andi_instruction |
  //                                            not_instruction |
  //                                            ori_instruction |
  //                                            eori_instruction
  static boolean logical_operation_instructions(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "logical_operation_instructions")) return false;
    boolean r;
    r = and_instruction(b, l + 1);
    if (!r) r = or_instruction(b, l + 1);
    if (!r) r = eor_instruction(b, l + 1);
    if (!r) r = andi_instruction(b, l + 1);
    if (!r) r = not_instruction(b, l + 1);
    if (!r) r = ori_instruction(b, l + 1);
    if (!r) r = eori_instruction(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // LPSTOP data_size_word? adm_imm
  public static boolean lpstop_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "lpstop_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", LPSTOP)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, LPSTOP_INSTRUCTION, "<instruction>");
    r = consumeToken(b, LPSTOP);
    p = r; // pin = 1
    r = r && report_error_(b, lpstop_instruction_1(b, l + 1));
    r = p && adm_imm(b, l + 1) && r;
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  // data_size_word?
  private static boolean lpstop_instruction_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "lpstop_instruction_1")) return false;
    data_size_word(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // LSL shift_tail
  public static boolean lsl_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "lsl_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", LSL)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, LSL_INSTRUCTION, "<instruction>");
    r = consumeToken(b, LSL);
    p = r; // pin = 1
    r = r && shift_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // LSR shift_tail
  public static boolean lsr_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "lsr_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", LSR)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, LSR_INSTRUCTION, "<instruction>");
    r = consumeToken(b, LSR);
    p = r; // pin = 1
    r = r && shift_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // move_instructions |
  //                          jump_instructions |
  //                          bCC_instructions |
  //                          add_sub_instructions |
  //                          data_movement_instructions |
  //                          misc_instructions |
  //                          cmp_instructions |
  //                          logical_operation_instructions |
  //                          shift_rotate_instructions |
  //                          bit_manipulation_instructions |
  //                          mul_div_instructions |
  //                          dbCC_instructions |
  //                          sCC_instructions |
  //                          bcd_instructions
  static boolean m68000_instructions(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "m68000_instructions")) return false;
    boolean r;
    r = move_instructions(b, l + 1);
    if (!r) r = jump_instructions(b, l + 1);
    if (!r) r = bCC_instructions(b, l + 1);
    if (!r) r = add_sub_instructions(b, l + 1);
    if (!r) r = data_movement_instructions(b, l + 1);
    if (!r) r = misc_instructions(b, l + 1);
    if (!r) r = cmp_instructions(b, l + 1);
    if (!r) r = logical_operation_instructions(b, l + 1);
    if (!r) r = shift_rotate_instructions(b, l + 1);
    if (!r) r = bit_manipulation_instructions(b, l + 1);
    if (!r) r = mul_div_instructions(b, l + 1);
    if (!r) r = dbCC_instructions(b, l + 1);
    if (!r) r = sCC_instructions(b, l + 1);
    if (!r) r = bcd_instructions(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // bfchg_instruction |
  //                                 bfclr_instruction |
  //                                 bfexts_instruction |
  //                                 bfextu_instruction |
  //                                 bfffo_instruction |
  //                                 bfins_instruction |
  //                                 bfset_instruction |
  //                                 bftst_instruction |
  //                                 callm_instruction |
  //                                 cas_instruction |
  //                                 cas2_instruction |
  //                                 chk2_instruction |
  //                                 cmp2_instruction |
  //                                 divsl_instruction |
  //                                 divul_instruction |
  //                                 pack_instruction |
  //                                 rtm_instruction |
  //                                 trapcc_instruction |
  //                                 trapcs_instruction |
  //                                 trapeq_instruction |
  //                                 trapf_instruction |
  //                                 trapge_instruction |
  //                                 trapgt_instruction |
  //                                 traphi_instruction |
  //                                 traphs_instruction |
  //                                 traple_instruction |
  //                                 traplo_instruction |
  //                                 trapls_instruction |
  //                                 traplt_instruction |
  //                                 trapmi_instruction |
  //                                 trapne_instruction |
  //                                 trappl_instruction |
  //                                 trapt_instruction |
  //                                 trapvc_instruction |
  //                                 trapvs_instruction |
  //                                 unpk_instruction
  static boolean m68020_instructions(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "m68020_instructions")) return false;
    boolean r;
    r = bfchg_instruction(b, l + 1);
    if (!r) r = bfclr_instruction(b, l + 1);
    if (!r) r = bfexts_instruction(b, l + 1);
    if (!r) r = bfextu_instruction(b, l + 1);
    if (!r) r = bfffo_instruction(b, l + 1);
    if (!r) r = bfins_instruction(b, l + 1);
    if (!r) r = bfset_instruction(b, l + 1);
    if (!r) r = bftst_instruction(b, l + 1);
    if (!r) r = callm_instruction(b, l + 1);
    if (!r) r = cas_instruction(b, l + 1);
    if (!r) r = cas2_instruction(b, l + 1);
    if (!r) r = chk2_instruction(b, l + 1);
    if (!r) r = cmp2_instruction(b, l + 1);
    if (!r) r = divsl_instruction(b, l + 1);
    if (!r) r = divul_instruction(b, l + 1);
    if (!r) r = pack_instruction(b, l + 1);
    if (!r) r = rtm_instruction(b, l + 1);
    if (!r) r = trapcc_instruction(b, l + 1);
    if (!r) r = trapcs_instruction(b, l + 1);
    if (!r) r = trapeq_instruction(b, l + 1);
    if (!r) r = trapf_instruction(b, l + 1);
    if (!r) r = trapge_instruction(b, l + 1);
    if (!r) r = trapgt_instruction(b, l + 1);
    if (!r) r = traphi_instruction(b, l + 1);
    if (!r) r = traphs_instruction(b, l + 1);
    if (!r) r = traple_instruction(b, l + 1);
    if (!r) r = traplo_instruction(b, l + 1);
    if (!r) r = trapls_instruction(b, l + 1);
    if (!r) r = traplt_instruction(b, l + 1);
    if (!r) r = trapmi_instruction(b, l + 1);
    if (!r) r = trapne_instruction(b, l + 1);
    if (!r) r = trappl_instruction(b, l + 1);
    if (!r) r = trapt_instruction(b, l + 1);
    if (!r) r = trapvc_instruction(b, l + 1);
    if (!r) r = trapvs_instruction(b, l + 1);
    if (!r) r = unpk_instruction(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // tst_instruction |
  //                               clr_instruction |
  //                               swap_instruction |
  //                               neg_instruction |
  //                               ext_instruction |
  //                               extb_instruction |
  //                               chk_instruction |
  //                               negx_instruction |
  //                               nop_instruction |
  //                               tas_instruction |
  //                               trap_instruction |
  //                               illegal_instruction |
  //                               reset_instruction |
  //                               stop_instruction |
  //                               trapv_instruction |
  //                               bkpt_instruction
  static boolean misc_instructions(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "misc_instructions")) return false;
    boolean r;
    r = tst_instruction(b, l + 1);
    if (!r) r = clr_instruction(b, l + 1);
    if (!r) r = swap_instruction(b, l + 1);
    if (!r) r = neg_instruction(b, l + 1);
    if (!r) r = ext_instruction(b, l + 1);
    if (!r) r = extb_instruction(b, l + 1);
    if (!r) r = chk_instruction(b, l + 1);
    if (!r) r = negx_instruction(b, l + 1);
    if (!r) r = nop_instruction(b, l + 1);
    if (!r) r = tas_instruction(b, l + 1);
    if (!r) r = trap_instruction(b, l + 1);
    if (!r) r = illegal_instruction(b, l + 1);
    if (!r) r = reset_instruction(b, l + 1);
    if (!r) r = stop_instruction(b, l + 1);
    if (!r) r = trapv_instruction(b, l + 1);
    if (!r) r = bkpt_instruction(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // MOVE
  //                      (
  //                        move_tail_ard_alterable |
  //                        move_tail_data_alterable_data |
  //                        move_tail_ccr_alterable_data |
  //                        move_tail_sr_alterable_data |
  //                        move_tail_data_ccr |
  //                        move_tail_data_sr |
  //                        move_tail_usp_ard |
  //                        move_tail_ard_usp |
  //                        tail_data_size_word_long___all__ard
  //                      )
  public static boolean move_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "move_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", MOVE)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, MOVE_INSTRUCTION, "<instruction>");
    r = consumeToken(b, MOVE);
    p = r; // pin = 1
    r = r && move_instruction_1(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  // move_tail_ard_alterable |
  //                        move_tail_data_alterable_data |
  //                        move_tail_ccr_alterable_data |
  //                        move_tail_sr_alterable_data |
  //                        move_tail_data_ccr |
  //                        move_tail_data_sr |
  //                        move_tail_usp_ard |
  //                        move_tail_ard_usp |
  //                        tail_data_size_word_long___all__ard
  private static boolean move_instruction_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "move_instruction_1")) return false;
    boolean r;
    r = move_tail_ard_alterable(b, l + 1);
    if (!r) r = move_tail_data_alterable_data(b, l + 1);
    if (!r) r = move_tail_ccr_alterable_data(b, l + 1);
    if (!r) r = move_tail_sr_alterable_data(b, l + 1);
    if (!r) r = move_tail_data_ccr(b, l + 1);
    if (!r) r = move_tail_data_sr(b, l + 1);
    if (!r) r = move_tail_usp_ard(b, l + 1);
    if (!r) r = move_tail_ard_usp(b, l + 1);
    if (!r) r = tail_data_size_word_long___all__ard(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // move_instruction |
  //                               moveq_instruction |
  //                               movem_instruction |
  //                               movea_instruction |
  //                               moves_instruction |
  //                               movec_instruction |
  //                               movep_instruction
  static boolean move_instructions(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "move_instructions")) return false;
    boolean r;
    r = move_instruction(b, l + 1);
    if (!r) r = moveq_instruction(b, l + 1);
    if (!r) r = movem_instruction(b, l + 1);
    if (!r) r = movea_instruction(b, l + 1);
    if (!r) r = moves_instruction(b, l + 1);
    if (!r) r = movec_instruction(b, l + 1);
    if (!r) r = movep_instruction(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // data_size_word_long? adm_ard COMMA operand_alterable
  static boolean move_tail_ard_alterable(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "move_tail_ard_alterable")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = move_tail_ard_alterable_0(b, l + 1);
    r = r && adm_ard(b, l + 1);
    r = r && consumeToken(b, COMMA);
    r = r && operand_alterable(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // data_size_word_long?
  private static boolean move_tail_ard_alterable_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "move_tail_ard_alterable_0")) return false;
    data_size_word_long(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // data_size_long? adm_ard COMMA adm_usp
  static boolean move_tail_ard_usp(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "move_tail_ard_usp")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = move_tail_ard_usp_0(b, l + 1);
    r = r && adm_ard(b, l + 1);
    r = r && consumeToken(b, COMMA);
    r = r && adm_usp(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // data_size_long?
  private static boolean move_tail_ard_usp_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "move_tail_ard_usp_0")) return false;
    data_size_long(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // data_size_word? adm_ccr COMMA operand_alterable_data
  static boolean move_tail_ccr_alterable_data(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "move_tail_ccr_alterable_data")) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_);
    r = move_tail_ccr_alterable_data_0(b, l + 1);
    r = r && adm_ccr(b, l + 1);
    p = r; // pin = 2
    r = r && report_error_(b, consumeToken(b, COMMA));
    r = p && operand_alterable_data(b, l + 1) && r;
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  // data_size_word?
  private static boolean move_tail_ccr_alterable_data_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "move_tail_ccr_alterable_data_0")) return false;
    data_size_word(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // data_size_all? operand_data COMMA operand_alterable_data
  static boolean move_tail_data_alterable_data(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "move_tail_data_alterable_data")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = move_tail_data_alterable_data_0(b, l + 1);
    r = r && operand_data(b, l + 1);
    r = r && consumeToken(b, COMMA);
    r = r && operand_alterable_data(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // data_size_all?
  private static boolean move_tail_data_alterable_data_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "move_tail_data_alterable_data_0")) return false;
    data_size_all(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // data_size_word? operand_data COMMA adm_ccr
  static boolean move_tail_data_ccr(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "move_tail_data_ccr")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = move_tail_data_ccr_0(b, l + 1);
    r = r && operand_data(b, l + 1);
    r = r && consumeToken(b, COMMA);
    r = r && adm_ccr(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // data_size_word?
  private static boolean move_tail_data_ccr_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "move_tail_data_ccr_0")) return false;
    data_size_word(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // data_size_word? operand_data COMMA adm_sr
  static boolean move_tail_data_sr(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "move_tail_data_sr")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = move_tail_data_sr_0(b, l + 1);
    r = r && operand_data(b, l + 1);
    r = r && consumeToken(b, COMMA);
    r = r && adm_sr(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // data_size_word?
  private static boolean move_tail_data_sr_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "move_tail_data_sr_0")) return false;
    data_size_word(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // data_size_word? adm_sr COMMA operand_alterable_data
  static boolean move_tail_sr_alterable_data(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "move_tail_sr_alterable_data")) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_);
    r = move_tail_sr_alterable_data_0(b, l + 1);
    r = r && adm_sr(b, l + 1);
    p = r; // pin = 2
    r = r && report_error_(b, consumeToken(b, COMMA));
    r = p && operand_alterable_data(b, l + 1) && r;
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  // data_size_word?
  private static boolean move_tail_sr_alterable_data_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "move_tail_sr_alterable_data_0")) return false;
    data_size_word(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // data_size_long? adm_usp COMMA adm_ard
  static boolean move_tail_usp_ard(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "move_tail_usp_ard")) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_);
    r = move_tail_usp_ard_0(b, l + 1);
    r = r && adm_usp(b, l + 1);
    p = r; // pin = 2
    r = r && report_error_(b, consumeToken(b, COMMA));
    r = p && adm_ard(b, l + 1) && r;
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  // data_size_long?
  private static boolean move_tail_usp_ard_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "move_tail_usp_ard_0")) return false;
    data_size_long(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // MOVEA
  //                       (
  //                         move_tail_ard_alterable |            // deprecated
  //                         move_tail_data_alterable_data |      // deprecated
  //                         tail_data_size_word_long___all__ard
  //                       )
  public static boolean movea_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "movea_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", MOVEA)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, MOVEA_INSTRUCTION, "<instruction>");
    r = consumeToken(b, MOVEA);
    p = r; // pin = 1
    r = r && movea_instruction_1(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  // move_tail_ard_alterable |            // deprecated
  //                         move_tail_data_alterable_data |      // deprecated
  //                         tail_data_size_word_long___all__ard
  private static boolean movea_instruction_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "movea_instruction_1")) return false;
    boolean r;
    r = move_tail_ard_alterable(b, l + 1);
    if (!r) r = move_tail_data_alterable_data(b, l + 1);
    if (!r) r = tail_data_size_word_long___all__ard(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // operand_ctrl_register COMMA adm_rrd
  static boolean movec_from_ctrl_tail(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "movec_from_ctrl_tail")) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_);
    r = operand_ctrl_register(b, l + 1);
    p = r; // pin = 1
    r = r && report_error_(b, consumeToken(b, COMMA));
    r = p && adm_rrd(b, l + 1) && r;
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // MOVEC data_size_long?
  //                       (
  //                         movec_from_ctrl_tail |
  //                         movec_to_ctrl_tail
  //                       )
  public static boolean movec_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "movec_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", MOVEC)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, MOVEC_INSTRUCTION, "<instruction>");
    r = consumeToken(b, MOVEC);
    p = r; // pin = 1
    r = r && report_error_(b, movec_instruction_1(b, l + 1));
    r = p && movec_instruction_2(b, l + 1) && r;
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  // data_size_long?
  private static boolean movec_instruction_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "movec_instruction_1")) return false;
    data_size_long(b, l + 1);
    return true;
  }

  // movec_from_ctrl_tail |
  //                         movec_to_ctrl_tail
  private static boolean movec_instruction_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "movec_instruction_2")) return false;
    boolean r;
    r = movec_from_ctrl_tail(b, l + 1);
    if (!r) r = movec_to_ctrl_tail(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // adm_rrd COMMA operand_ctrl_register
  static boolean movec_to_ctrl_tail(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "movec_to_ctrl_tail")) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_);
    r = adm_rrd(b, l + 1);
    p = r; // pin = 1
    r = r && report_error_(b, consumeToken(b, COMMA));
    r = p && operand_ctrl_register(b, l + 1) && r;
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // MOVEM data_size_word_long?
  //                       (
  //                         movem_tail_register_list_apd |
  //                         movem_tail_register_list_alterable_control |
  //                         movem_tail_restore_operands_register_list |
  //                         movem_tail_register_list_imm_apd |
  //                         movem_tail_register_list_imm_alterable_control |
  //                         movem_tail_restore_operands_register_list_imm
  //                       )
  public static boolean movem_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "movem_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", MOVEM)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, MOVEM_INSTRUCTION, "<instruction>");
    r = consumeToken(b, MOVEM);
    p = r; // pin = 1
    r = r && report_error_(b, movem_instruction_1(b, l + 1));
    r = p && movem_instruction_2(b, l + 1) && r;
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  // data_size_word_long?
  private static boolean movem_instruction_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "movem_instruction_1")) return false;
    data_size_word_long(b, l + 1);
    return true;
  }

  // movem_tail_register_list_apd |
  //                         movem_tail_register_list_alterable_control |
  //                         movem_tail_restore_operands_register_list |
  //                         movem_tail_register_list_imm_apd |
  //                         movem_tail_register_list_imm_alterable_control |
  //                         movem_tail_restore_operands_register_list_imm
  private static boolean movem_instruction_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "movem_instruction_2")) return false;
    boolean r;
    r = movem_tail_register_list_apd(b, l + 1);
    if (!r) r = movem_tail_register_list_alterable_control(b, l + 1);
    if (!r) r = movem_tail_restore_operands_register_list(b, l + 1);
    if (!r) r = movem_tail_register_list_imm_apd(b, l + 1);
    if (!r) r = movem_tail_register_list_imm_alterable_control(b, l + 1);
    if (!r) r = movem_tail_restore_operands_register_list_imm(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // adm_register_list COMMA operand_alterable_control
  static boolean movem_tail_register_list_alterable_control(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "movem_tail_register_list_alterable_control")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = adm_register_list(b, l + 1);
    r = r && consumeToken(b, COMMA);
    r = r && operand_alterable_control(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // adm_register_list COMMA adm_apd
  static boolean movem_tail_register_list_apd(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "movem_tail_register_list_apd")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = adm_register_list(b, l + 1);
    r = r && consumeToken(b, COMMA);
    r = r && adm_apd(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // adm_imm COMMA operand_alterable_control
  static boolean movem_tail_register_list_imm_alterable_control(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "movem_tail_register_list_imm_alterable_control")) return false;
    if (!nextTokenIs(b, HASH)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = adm_imm(b, l + 1);
    r = r && consumeToken(b, COMMA);
    r = r && operand_alterable_control(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // adm_imm COMMA adm_apd
  static boolean movem_tail_register_list_imm_apd(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "movem_tail_register_list_imm_apd")) return false;
    if (!nextTokenIs(b, HASH)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = adm_imm(b, l + 1);
    r = r && consumeToken(b, COMMA);
    r = r && adm_apd(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // operand_restore_operands COMMA adm_register_list
  static boolean movem_tail_restore_operands_register_list(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "movem_tail_restore_operands_register_list")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = operand_restore_operands(b, l + 1);
    r = r && consumeToken(b, COMMA);
    r = r && adm_register_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // operand_restore_operands COMMA adm_imm
  static boolean movem_tail_restore_operands_register_list_imm(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "movem_tail_restore_operands_register_list_imm")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = operand_restore_operands(b, l + 1);
    r = r && consumeToken(b, COMMA);
    r = r && adm_imm(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // MOVEP data_size_word_long?
  //                       (
  //                         movep_tail_drd_adi |
  //                         movep_tail_adi_drd
  //                       )
  public static boolean movep_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "movep_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", MOVEP)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, MOVEP_INSTRUCTION, "<instruction>");
    r = consumeToken(b, MOVEP);
    p = r; // pin = 1
    r = r && report_error_(b, movep_instruction_1(b, l + 1));
    r = p && movep_instruction_2(b, l + 1) && r;
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  // data_size_word_long?
  private static boolean movep_instruction_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "movep_instruction_1")) return false;
    data_size_word_long(b, l + 1);
    return true;
  }

  // movep_tail_drd_adi |
  //                         movep_tail_adi_drd
  private static boolean movep_instruction_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "movep_instruction_2")) return false;
    boolean r;
    r = movep_tail_drd_adi(b, l + 1);
    if (!r) r = movep_tail_adi_drd(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // adm_adi COMMA adm_drd
  static boolean movep_tail_adi_drd(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "movep_tail_adi_drd")) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_);
    r = adm_adi(b, l + 1);
    p = r; // pin = 1
    r = r && report_error_(b, consumeToken(b, COMMA));
    r = p && adm_drd(b, l + 1) && r;
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // adm_drd COMMA adm_adi
  static boolean movep_tail_drd_adi(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "movep_tail_drd_adi")) return false;
    if (!nextTokenIs(b, DATA_REGISTER)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_);
    r = adm_drd(b, l + 1);
    p = r; // pin = 1
    r = r && report_error_(b, consumeToken(b, COMMA));
    r = p && adm_adi(b, l + 1) && r;
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // MOVEQ data_size_long?
  //                       adm_quick COMMA adm_drd
  public static boolean moveq_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "moveq_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", MOVEQ)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, MOVEQ_INSTRUCTION, "<instruction>");
    r = consumeToken(b, MOVEQ);
    p = r; // pin = 1
    r = r && report_error_(b, moveq_instruction_1(b, l + 1));
    r = p && report_error_(b, adm_quick(b, l + 1)) && r;
    r = p && report_error_(b, consumeToken(b, COMMA)) && r;
    r = p && adm_drd(b, l + 1) && r;
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  // data_size_long?
  private static boolean moveq_instruction_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "moveq_instruction_1")) return false;
    data_size_long(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // MOVES data_size_all?
  //                       (
  //                         moves_tail_from |
  //                         moves_tail_to
  //                       )
  public static boolean moves_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "moves_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", MOVES)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, MOVES_INSTRUCTION, "<instruction>");
    r = consumeToken(b, MOVES);
    p = r; // pin = 1
    r = r && report_error_(b, moves_instruction_1(b, l + 1));
    r = p && moves_instruction_2(b, l + 1) && r;
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  // data_size_all?
  private static boolean moves_instruction_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "moves_instruction_1")) return false;
    data_size_all(b, l + 1);
    return true;
  }

  // moves_tail_from |
  //                         moves_tail_to
  private static boolean moves_instruction_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "moves_instruction_2")) return false;
    boolean r;
    r = moves_tail_from(b, l + 1);
    if (!r) r = moves_tail_to(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // operand_alterable_memory COMMA adm_rrd
  static boolean moves_tail_from(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "moves_tail_from")) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_);
    r = operand_alterable_memory(b, l + 1);
    p = r; // pin = 1
    r = r && report_error_(b, consumeToken(b, COMMA));
    r = p && adm_rrd(b, l + 1) && r;
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // adm_rrd COMMA operand_alterable_memory
  static boolean moves_tail_to(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "moves_tail_to")) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_);
    r = adm_rrd(b, l + 1);
    p = r; // pin = 1
    r = r && report_error_(b, consumeToken(b, COMMA));
    r = p && operand_alterable_memory(b, l + 1) && r;
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // mulu_instruction |
  //                                  muls_instruction |
  //                                  divu_instruction |
  //                                  divs_instruction
  static boolean mul_div_instructions(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "mul_div_instructions")) return false;
    boolean r;
    r = mulu_instruction(b, l + 1);
    if (!r) r = muls_instruction(b, l + 1);
    if (!r) r = divu_instruction(b, l + 1);
    if (!r) r = divs_instruction(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // mul_div_tail_data_double_drd | mul_div_tail_data_drd
  static boolean mul_div_tail(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "mul_div_tail")) return false;
    boolean r;
    r = mul_div_tail_data_double_drd(b, l + 1);
    if (!r) r = mul_div_tail_data_drd(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // data_size_long?      operand_data COMMA adm_double_drd
  static boolean mul_div_tail_data_double_drd(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "mul_div_tail_data_double_drd")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = mul_div_tail_data_double_drd_0(b, l + 1);
    r = r && operand_data(b, l + 1);
    r = r && consumeToken(b, COMMA);
    r = r && adm_double_drd(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // data_size_long?
  private static boolean mul_div_tail_data_double_drd_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "mul_div_tail_data_double_drd_0")) return false;
    data_size_long(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // data_size_word_long? operand_data COMMA adm_drd
  static boolean mul_div_tail_data_drd(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "mul_div_tail_data_drd")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = mul_div_tail_data_drd_0(b, l + 1);
    r = r && operand_data(b, l + 1);
    r = r && consumeToken(b, COMMA);
    r = r && adm_drd(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // data_size_word_long?
  private static boolean mul_div_tail_data_drd_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "mul_div_tail_data_drd_0")) return false;
    data_size_word_long(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // MULS mul_div_tail
  public static boolean muls_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "muls_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", MULS)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, MULS_INSTRUCTION, "<instruction>");
    r = consumeToken(b, MULS);
    p = r; // pin = 1
    r = r && mul_div_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // MULU mul_div_tail
  public static boolean mulu_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "mulu_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", MULU)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, MULU_INSTRUCTION, "<instruction>");
    r = consumeToken(b, MULU);
    p = r; // pin = 1
    r = r && mul_div_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // NBCD data_size_byte? operand_alterable_data
  public static boolean nbcd_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "nbcd_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", NBCD)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, NBCD_INSTRUCTION, "<instruction>");
    r = consumeToken(b, NBCD);
    p = r; // pin = 1
    r = r && report_error_(b, nbcd_instruction_1(b, l + 1));
    r = p && operand_alterable_data(b, l + 1) && r;
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  // data_size_byte?
  private static boolean nbcd_instruction_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "nbcd_instruction_1")) return false;
    data_size_byte(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // NEG tail_data_size_all___alterable_data
  public static boolean neg_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "neg_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", NEG)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, NEG_INSTRUCTION, "<instruction>");
    r = consumeToken(b, NEG);
    p = r; // pin = 1
    r = r && tail_data_size_all___alterable_data(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // NEGX tail_data_size_all___alterable_data
  public static boolean negx_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "negx_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", NEGX)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, NEGX_INSTRUCTION, "<instruction>");
    r = consumeToken(b, NEGX);
    p = r; // pin = 1
    r = r && tail_data_size_all___alterable_data(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // NOP
  public static boolean nop_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "nop_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", NOP)) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, NOP_INSTRUCTION, "<instruction>");
    r = consumeToken(b, NOP);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  /* ********************************************************** */
  // NOT tail_data_size_all___alterable_data
  public static boolean not_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "not_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", NOT)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, NOT_INSTRUCTION, "<instruction>");
    r = consumeToken(b, NOT);
    p = r; // pin = 1
    r = r && tail_data_size_all___alterable_data(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // (adm_drd | operand_alterable_control) bit_field_specifier
  static boolean operand_bit_field_bd(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "operand_bit_field_bd")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, null, "<BIT_FIELD>");
    r = operand_bit_field_bd_0(b, l + 1);
    r = r && bit_field_specifier(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // adm_drd | operand_alterable_control
  private static boolean operand_bit_field_bd_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "operand_bit_field_bd_0")) return false;
    boolean r;
    r = adm_drd(b, l + 1);
    if (!r) r = operand_alterable_control(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // (adm_drd | operand_control) bit_field_specifier
  static boolean operand_bit_field_bs(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "operand_bit_field_bs")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, null, "<BIT_FIELD>");
    r = operand_bit_field_bs_0(b, l + 1);
    r = r && bit_field_specifier(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // adm_drd | operand_control
  private static boolean operand_bit_field_bs_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "operand_bit_field_bs_0")) return false;
    boolean r;
    r = adm_drd(b, l + 1);
    if (!r) r = operand_control(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // OR bool_tail
  public static boolean or_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "or_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", OR)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, OR_INSTRUCTION, "<instruction>");
    r = consumeToken(b, OR);
    p = r; // pin = 1
    r = r && bool_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // ORI bool_i_tail
  public static boolean ori_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "ori_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", ORI)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, ORI_INSTRUCTION, "<instruction>");
    r = consumeToken(b, ORI);
    p = r; // pin = 1
    r = r && bool_i_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // PACK pack_unpk_tail
  public static boolean pack_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "pack_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", PACK)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, PACK_INSTRUCTION, "<instruction>");
    r = consumeToken(b, PACK);
    p = r; // pin = 1
    r = r && pack_unpk_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // (adm_drd COMMA adm_drd | adm_apd COMMA adm_apd) COMMA adm_quick
  static boolean pack_unpk_tail(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "pack_unpk_tail")) return false;
    if (!nextTokenIs(b, "", DATA_REGISTER, MINUS)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_);
    r = pack_unpk_tail_0(b, l + 1);
    p = r; // pin = 1
    r = r && report_error_(b, consumeToken(b, COMMA));
    r = p && adm_quick(b, l + 1) && r;
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  // adm_drd COMMA adm_drd | adm_apd COMMA adm_apd
  private static boolean pack_unpk_tail_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "pack_unpk_tail_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = pack_unpk_tail_0_0(b, l + 1);
    if (!r) r = pack_unpk_tail_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // adm_drd COMMA adm_drd
  private static boolean pack_unpk_tail_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "pack_unpk_tail_0_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = adm_drd(b, l + 1);
    r = r && consumeToken(b, COMMA);
    r = r && adm_drd(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // adm_apd COMMA adm_apd
  private static boolean pack_unpk_tail_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "pack_unpk_tail_0_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = adm_apd(b, l + 1);
    r = r && consumeToken(b, COMMA);
    r = r && adm_apd(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // PEA data_size_long? operand_control
  public static boolean pea_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "pea_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", PEA)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, PEA_INSTRUCTION, "<instruction>");
    r = consumeToken(b, PEA);
    p = r; // pin = 1
    r = r && report_error_(b, pea_instruction_1(b, l + 1));
    r = p && operand_control(b, l + 1) && r;
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  // data_size_long?
  private static boolean pea_instruction_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "pea_instruction_1")) return false;
    data_size_long(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // RESET
  public static boolean reset_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "reset_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", RESET)) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, RESET_INSTRUCTION, "<instruction>");
    r = consumeToken(b, RESET);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  /* ********************************************************** */
  // ROL shift_tail
  public static boolean rol_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "rol_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", ROL)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, ROL_INSTRUCTION, "<instruction>");
    r = consumeToken(b, ROL);
    p = r; // pin = 1
    r = r && shift_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // ROR shift_tail
  public static boolean ror_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "ror_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", ROR)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, ROR_INSTRUCTION, "<instruction>");
    r = consumeToken(b, ROR);
    p = r; // pin = 1
    r = r && shift_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // ROXL shift_tail
  public static boolean roxl_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "roxl_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", ROXL)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, ROXL_INSTRUCTION, "<instruction>");
    r = consumeToken(b, ROXL);
    p = r; // pin = 1
    r = r && shift_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // ROXR shift_tail
  public static boolean roxr_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "roxr_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", ROXR)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, ROXR_INSTRUCTION, "<instruction>");
    r = consumeToken(b, ROXR);
    p = r; // pin = 1
    r = r && shift_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // adm_quick
  static boolean rtd_displacement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "rtd_displacement")) return false;
    if (!nextTokenIs(b, "<#displacement>", HASH)) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, null, "<#displacement>");
    r = adm_quick(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  /* ********************************************************** */
  // RTD rtd_displacement
  public static boolean rtd_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "rtd_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", RTD)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, RTD_INSTRUCTION, "<instruction>");
    r = consumeToken(b, RTD);
    p = r; // pin = 1
    r = r && rtd_displacement(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // RTE
  public static boolean rte_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "rte_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", RTE)) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, RTE_INSTRUCTION, "<instruction>");
    r = consumeToken(b, RTE);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  /* ********************************************************** */
  // RTM adm_rrd
  public static boolean rtm_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "rtm_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", RTM)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, RTM_INSTRUCTION, "<instruction>");
    r = consumeToken(b, RTM);
    p = r; // pin = 1
    r = r && adm_rrd(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // RTR
  public static boolean rtr_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "rtr_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", RTR)) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, RTR_INSTRUCTION, "<instruction>");
    r = consumeToken(b, RTR);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  /* ********************************************************** */
  // RTS
  public static boolean rts_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "rts_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", RTS)) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, RTS_INSTRUCTION, "<instruction>");
    r = consumeToken(b, RTS);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  /* ********************************************************** */
  // st_instruction  |
  //                              sne_instruction |
  //                              sf_instruction  |
  //                              seq_instruction |
  //                              smi_instruction |
  //                              scs_instruction |
  //                              shi_instruction |
  //                              spl_instruction |
  //                              svs_instruction |
  //                              sge_instruction |
  //                              slo_instruction |
  //                              svc_instruction |
  //                              sgt_instruction |
  //                              scc_instruction |
  //                              sls_instruction |
  //                              shs_instruction |
  //                              sle_instruction |
  //                              slt_instruction
  static boolean sCC_instructions(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sCC_instructions")) return false;
    boolean r;
    r = st_instruction(b, l + 1);
    if (!r) r = sne_instruction(b, l + 1);
    if (!r) r = sf_instruction(b, l + 1);
    if (!r) r = seq_instruction(b, l + 1);
    if (!r) r = smi_instruction(b, l + 1);
    if (!r) r = scs_instruction(b, l + 1);
    if (!r) r = shi_instruction(b, l + 1);
    if (!r) r = spl_instruction(b, l + 1);
    if (!r) r = svs_instruction(b, l + 1);
    if (!r) r = sge_instruction(b, l + 1);
    if (!r) r = slo_instruction(b, l + 1);
    if (!r) r = svc_instruction(b, l + 1);
    if (!r) r = sgt_instruction(b, l + 1);
    if (!r) r = scc_instruction(b, l + 1);
    if (!r) r = sls_instruction(b, l + 1);
    if (!r) r = shs_instruction(b, l + 1);
    if (!r) r = sle_instruction(b, l + 1);
    if (!r) r = slt_instruction(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // data_size_byte? operand_alterable_data
  static boolean sCC_tail(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sCC_tail")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = sCC_tail_0(b, l + 1);
    r = r && operand_alterable_data(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // data_size_byte?
  private static boolean sCC_tail_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sCC_tail_0")) return false;
    data_size_byte(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // SBCD bcd_tail
  public static boolean sbcd_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sbcd_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", SBCD)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, SBCD_INSTRUCTION, "<instruction>");
    r = consumeToken(b, SBCD);
    p = r; // pin = 1
    r = r && bcd_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // SCC sCC_tail
  public static boolean scc_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "scc_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", SCC)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, SCC_INSTRUCTION, "<instruction>");
    r = consumeToken(b, SCC);
    p = r; // pin = 1
    r = r && sCC_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // SCS sCC_tail
  public static boolean scs_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "scs_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", SCS)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, SCS_INSTRUCTION, "<instruction>");
    r = consumeToken(b, SCS);
    p = r; // pin = 1
    r = r && sCC_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // SEQ sCC_tail
  public static boolean seq_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "seq_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", SEQ)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, SEQ_INSTRUCTION, "<instruction>");
    r = consumeToken(b, SEQ);
    p = r; // pin = 1
    r = r && sCC_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // SF  sCC_tail
  public static boolean sf_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sf_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", SF)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, SF_INSTRUCTION, "<instruction>");
    r = consumeToken(b, SF);
    p = r; // pin = 1
    r = r && sCC_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // SGE sCC_tail
  public static boolean sge_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sge_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", SGE)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, SGE_INSTRUCTION, "<instruction>");
    r = consumeToken(b, SGE);
    p = r; // pin = 1
    r = r && sCC_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // SGT sCC_tail
  public static boolean sgt_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sgt_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", SGT)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, SGT_INSTRUCTION, "<instruction>");
    r = consumeToken(b, SGT);
    p = r; // pin = 1
    r = r && sCC_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // SHI sCC_tail
  public static boolean shi_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "shi_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", SHI)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, SHI_INSTRUCTION, "<instruction>");
    r = consumeToken(b, SHI);
    p = r; // pin = 1
    r = r && sCC_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // lsl_instruction |
  //                                       lsr_instruction |
  //                                       asr_instruction |
  //                                       rol_instruction |
  //                                       asl_instruction |
  //                                       ror_instruction |
  //                                       roxl_instruction |
  //                                       roxr_instruction
  static boolean shift_rotate_instructions(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "shift_rotate_instructions")) return false;
    boolean r;
    r = lsl_instruction(b, l + 1);
    if (!r) r = lsr_instruction(b, l + 1);
    if (!r) r = asr_instruction(b, l + 1);
    if (!r) r = rol_instruction(b, l + 1);
    if (!r) r = asl_instruction(b, l + 1);
    if (!r) r = ror_instruction(b, l + 1);
    if (!r) r = roxl_instruction(b, l + 1);
    if (!r) r = roxr_instruction(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // shift_tail_alterable_memory |
  //     shift_tail_drd_drd |
  //     shift_tail_quick_drd |
  //     shift_tail_drd
  static boolean shift_tail(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "shift_tail")) return false;
    boolean r;
    r = shift_tail_alterable_memory(b, l + 1);
    if (!r) r = shift_tail_drd_drd(b, l + 1);
    if (!r) r = shift_tail_quick_drd(b, l + 1);
    if (!r) r = shift_tail_drd(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // data_size_word? operand_alterable_memory
  static boolean shift_tail_alterable_memory(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "shift_tail_alterable_memory")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = shift_tail_alterable_memory_0(b, l + 1);
    r = r && operand_alterable_memory(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // data_size_word?
  private static boolean shift_tail_alterable_memory_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "shift_tail_alterable_memory_0")) return false;
    data_size_word(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // data_size_all?  adm_drd
  static boolean shift_tail_drd(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "shift_tail_drd")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = shift_tail_drd_0(b, l + 1);
    r = r && adm_drd(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // data_size_all?
  private static boolean shift_tail_drd_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "shift_tail_drd_0")) return false;
    data_size_all(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // data_size_all?  adm_drd COMMA adm_drd
  static boolean shift_tail_drd_drd(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "shift_tail_drd_drd")) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_);
    r = shift_tail_drd_drd_0(b, l + 1);
    r = r && adm_drd(b, l + 1);
    r = r && consumeToken(b, COMMA);
    p = r; // pin = COMMA
    r = r && adm_drd(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  // data_size_all?
  private static boolean shift_tail_drd_drd_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "shift_tail_drd_drd_0")) return false;
    data_size_all(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // data_size_all?  adm_quick COMMA adm_drd
  static boolean shift_tail_quick_drd(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "shift_tail_quick_drd")) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_);
    r = shift_tail_quick_drd_0(b, l + 1);
    r = r && adm_quick(b, l + 1);
    p = r; // pin = adm_quick
    r = r && report_error_(b, consumeToken(b, COMMA));
    r = p && adm_drd(b, l + 1) && r;
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  // data_size_all?
  private static boolean shift_tail_quick_drd_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "shift_tail_quick_drd_0")) return false;
    data_size_all(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // SHS sCC_tail
  public static boolean shs_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "shs_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", SHS)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, SHS_INSTRUCTION, "<instruction>");
    r = consumeToken(b, SHS);
    p = r; // pin = 1
    r = r && sCC_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // SLE sCC_tail
  public static boolean sle_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sle_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", SLE)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, SLE_INSTRUCTION, "<instruction>");
    r = consumeToken(b, SLE);
    p = r; // pin = 1
    r = r && sCC_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // SLO sCC_tail
  public static boolean slo_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "slo_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", SLO)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, SLO_INSTRUCTION, "<instruction>");
    r = consumeToken(b, SLO);
    p = r; // pin = 1
    r = r && sCC_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // SLS sCC_tail
  public static boolean sls_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sls_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", SLS)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, SLS_INSTRUCTION, "<instruction>");
    r = consumeToken(b, SLS);
    p = r; // pin = 1
    r = r && sCC_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // SLT sCC_tail
  public static boolean slt_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "slt_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", SLT)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, SLT_INSTRUCTION, "<instruction>");
    r = consumeToken(b, SLT);
    p = r; // pin = 1
    r = r && sCC_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // SMI sCC_tail
  public static boolean smi_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "smi_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", SMI)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, SMI_INSTRUCTION, "<instruction>");
    r = consumeToken(b, SMI);
    p = r; // pin = 1
    r = r && sCC_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // SNE sCC_tail
  public static boolean sne_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sne_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", SNE)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, SNE_INSTRUCTION, "<instruction>");
    r = consumeToken(b, SNE);
    p = r; // pin = 1
    r = r && sCC_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // SPL sCC_tail
  public static boolean spl_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "spl_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", SPL)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, SPL_INSTRUCTION, "<instruction>");
    r = consumeToken(b, SPL);
    p = r; // pin = 1
    r = r && sCC_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // ST  sCC_tail
  public static boolean st_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "st_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", ST)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, ST_INSTRUCTION, "<instruction>");
    r = consumeToken(b, ST);
    p = r; // pin = 1
    r = r && sCC_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // STOP adm_quick
  public static boolean stop_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "stop_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", STOP)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, STOP_INSTRUCTION, "<instruction>");
    r = consumeToken(b, STOP);
    p = r; // pin = 1
    r = r && adm_quick(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // SUB add_sub_tail
  public static boolean sub_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sub_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", SUB)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, SUB_INSTRUCTION, "<instruction>");
    r = consumeToken(b, SUB);
    p = r; // pin = 1
    r = r && add_sub_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // SUBA tail_data_size_word_long___all__ard
  public static boolean suba_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "suba_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", SUBA)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, SUBA_INSTRUCTION, "<instruction>");
    r = consumeToken(b, SUBA);
    p = r; // pin = 1
    r = r && tail_data_size_word_long___all__ard(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // SUBI tail_data_size_all___imm_alterable_data
  public static boolean subi_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "subi_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", SUBI)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, SUBI_INSTRUCTION, "<instruction>");
    r = consumeToken(b, SUBI);
    p = r; // pin = 1
    r = r && tail_data_size_all___imm_alterable_data(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // SUBQ add_sub_q_tail
  public static boolean subq_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "subq_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", SUBQ)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, SUBQ_INSTRUCTION, "<instruction>");
    r = consumeToken(b, SUBQ);
    p = r; // pin = 1
    r = r && add_sub_q_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // SUBX add_sub_x_tail
  public static boolean subx_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "subx_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", SUBX)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, SUBX_INSTRUCTION, "<instruction>");
    r = consumeToken(b, SUBX);
    p = r; // pin = 1
    r = r && add_sub_x_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // SVC sCC_tail
  public static boolean svc_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "svc_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", SVC)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, SVC_INSTRUCTION, "<instruction>");
    r = consumeToken(b, SVC);
    p = r; // pin = 1
    r = r && sCC_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // SVS sCC_tail
  public static boolean svs_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "svs_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", SVS)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, SVS_INSTRUCTION, "<instruction>");
    r = consumeToken(b, SVS);
    p = r; // pin = 1
    r = r && sCC_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // SWAP data_size_word? adm_drd
  public static boolean swap_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "swap_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", SWAP)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, SWAP_INSTRUCTION, "<instruction>");
    r = consumeToken(b, SWAP);
    p = r; // pin = 1
    r = r && report_error_(b, swap_instruction_1(b, l + 1));
    r = p && adm_drd(b, l + 1) && r;
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  // data_size_word?
  private static boolean swap_instruction_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "swap_instruction_1")) return false;
    data_size_word(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // data_size_all? operand_alterable_data
  static boolean tail_data_size_all___alterable_data(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "tail_data_size_all___alterable_data")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = tail_data_size_all___alterable_data_0(b, l + 1);
    r = r && operand_alterable_data(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // data_size_all?
  private static boolean tail_data_size_all___alterable_data_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "tail_data_size_all___alterable_data_0")) return false;
    data_size_all(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // data_size_all? adm_imm COMMA operand_alterable_data
  static boolean tail_data_size_all___imm_alterable_data(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "tail_data_size_all___imm_alterable_data")) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_);
    r = tail_data_size_all___imm_alterable_data_0(b, l + 1);
    r = r && adm_imm(b, l + 1);
    p = r; // pin = 2
    r = r && report_error_(b, consumeToken(b, COMMA));
    r = p && operand_alterable_data(b, l + 1) && r;
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  // data_size_all?
  private static boolean tail_data_size_all___imm_alterable_data_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "tail_data_size_all___imm_alterable_data_0")) return false;
    data_size_all(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // data_size_word_long? operand_all COMMA adm_ard
  static boolean tail_data_size_word_long___all__ard(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "tail_data_size_word_long___all__ard")) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_);
    r = tail_data_size_word_long___all__ard_0(b, l + 1);
    r = r && operand_all(b, l + 1);
    p = r; // pin = 2
    r = r && report_error_(b, consumeToken(b, COMMA));
    r = p && adm_ard(b, l + 1) && r;
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  // data_size_word_long?
  private static boolean tail_data_size_word_long___all__ard_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "tail_data_size_word_long___all__ard_0")) return false;
    data_size_word_long(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // TAS data_size_byte? operand_alterable_data
  public static boolean tas_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "tas_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", TAS)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, TAS_INSTRUCTION, "<instruction>");
    r = consumeToken(b, TAS);
    p = r; // pin = 1
    r = r && report_error_(b, tas_instruction_1(b, l + 1));
    r = p && operand_alterable_data(b, l + 1) && r;
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  // data_size_byte?
  private static boolean tas_instruction_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "tas_instruction_1")) return false;
    data_size_byte(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // data_size_all? (adm_double_drd | operand_control) COMMA adm_drd
  static boolean tbl_x_tail(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "tbl_x_tail")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = tbl_x_tail_0(b, l + 1);
    r = r && tbl_x_tail_1(b, l + 1);
    r = r && consumeToken(b, COMMA);
    r = r && adm_drd(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // data_size_all?
  private static boolean tbl_x_tail_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "tbl_x_tail_0")) return false;
    data_size_all(b, l + 1);
    return true;
  }

  // adm_double_drd | operand_control
  private static boolean tbl_x_tail_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "tbl_x_tail_1")) return false;
    boolean r;
    r = adm_double_drd(b, l + 1);
    if (!r) r = operand_control(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // TBLS tbl_x_tail
  public static boolean tbls_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "tbls_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", TBLS)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, TBLS_INSTRUCTION, "<instruction>");
    r = consumeToken(b, TBLS);
    p = r; // pin = 1
    r = r && tbl_x_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // TBLSN tbl_x_tail
  public static boolean tblsn_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "tblsn_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", TBLSN)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, TBLSN_INSTRUCTION, "<instruction>");
    r = consumeToken(b, TBLSN);
    p = r; // pin = 1
    r = r && tbl_x_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // TBLU tbl_x_tail
  public static boolean tblu_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "tblu_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", TBLU)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, TBLU_INSTRUCTION, "<instruction>");
    r = consumeToken(b, TBLU);
    p = r; // pin = 1
    r = r && tbl_x_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // TBLUN tbl_x_tail
  public static boolean tblun_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "tblun_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", TBLUN)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, TBLUN_INSTRUCTION, "<instruction>");
    r = consumeToken(b, TBLUN);
    p = r; // pin = 1
    r = r && tbl_x_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // (data_size_word_long adm_imm)?
  static boolean trap_condition_tail(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "trap_condition_tail")) return false;
    trap_condition_tail_0(b, l + 1);
    return true;
  }

  // data_size_word_long adm_imm
  private static boolean trap_condition_tail_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "trap_condition_tail_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = data_size_word_long(b, l + 1);
    r = r && adm_imm(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // TRAP adm_quick
  public static boolean trap_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "trap_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", TRAP)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, TRAP_INSTRUCTION, "<instruction>");
    r = consumeToken(b, TRAP);
    p = r; // pin = 1
    r = r && adm_quick(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // TRAPCC trap_condition_tail
  public static boolean trapcc_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "trapcc_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", TRAPCC)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, TRAPCC_INSTRUCTION, "<instruction>");
    r = consumeToken(b, TRAPCC);
    p = r; // pin = 1
    r = r && trap_condition_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // TRAPCS trap_condition_tail
  public static boolean trapcs_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "trapcs_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", TRAPCS)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, TRAPCS_INSTRUCTION, "<instruction>");
    r = consumeToken(b, TRAPCS);
    p = r; // pin = 1
    r = r && trap_condition_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // TRAPEQ trap_condition_tail
  public static boolean trapeq_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "trapeq_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", TRAPEQ)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, TRAPEQ_INSTRUCTION, "<instruction>");
    r = consumeToken(b, TRAPEQ);
    p = r; // pin = 1
    r = r && trap_condition_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // TRAPF trap_condition_tail
  public static boolean trapf_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "trapf_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", TRAPF)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, TRAPF_INSTRUCTION, "<instruction>");
    r = consumeToken(b, TRAPF);
    p = r; // pin = 1
    r = r && trap_condition_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // TRAPGE trap_condition_tail
  public static boolean trapge_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "trapge_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", TRAPGE)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, TRAPGE_INSTRUCTION, "<instruction>");
    r = consumeToken(b, TRAPGE);
    p = r; // pin = 1
    r = r && trap_condition_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // TRAPGT trap_condition_tail
  public static boolean trapgt_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "trapgt_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", TRAPGT)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, TRAPGT_INSTRUCTION, "<instruction>");
    r = consumeToken(b, TRAPGT);
    p = r; // pin = 1
    r = r && trap_condition_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // TRAPHI trap_condition_tail
  public static boolean traphi_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "traphi_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", TRAPHI)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, TRAPHI_INSTRUCTION, "<instruction>");
    r = consumeToken(b, TRAPHI);
    p = r; // pin = 1
    r = r && trap_condition_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // TRAPHS trap_condition_tail
  public static boolean traphs_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "traphs_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", TRAPHS)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, TRAPHS_INSTRUCTION, "<instruction>");
    r = consumeToken(b, TRAPHS);
    p = r; // pin = 1
    r = r && trap_condition_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // TRAPLE trap_condition_tail
  public static boolean traple_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "traple_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", TRAPLE)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, TRAPLE_INSTRUCTION, "<instruction>");
    r = consumeToken(b, TRAPLE);
    p = r; // pin = 1
    r = r && trap_condition_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // TRAPLO trap_condition_tail
  public static boolean traplo_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "traplo_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", TRAPLO)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, TRAPLO_INSTRUCTION, "<instruction>");
    r = consumeToken(b, TRAPLO);
    p = r; // pin = 1
    r = r && trap_condition_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // TRAPLS trap_condition_tail
  public static boolean trapls_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "trapls_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", TRAPLS)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, TRAPLS_INSTRUCTION, "<instruction>");
    r = consumeToken(b, TRAPLS);
    p = r; // pin = 1
    r = r && trap_condition_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // TRAPLT trap_condition_tail
  public static boolean traplt_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "traplt_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", TRAPLT)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, TRAPLT_INSTRUCTION, "<instruction>");
    r = consumeToken(b, TRAPLT);
    p = r; // pin = 1
    r = r && trap_condition_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // TRAPMI trap_condition_tail
  public static boolean trapmi_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "trapmi_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", TRAPMI)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, TRAPMI_INSTRUCTION, "<instruction>");
    r = consumeToken(b, TRAPMI);
    p = r; // pin = 1
    r = r && trap_condition_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // TRAPNE trap_condition_tail
  public static boolean trapne_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "trapne_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", TRAPNE)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, TRAPNE_INSTRUCTION, "<instruction>");
    r = consumeToken(b, TRAPNE);
    p = r; // pin = 1
    r = r && trap_condition_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // TRAPPL trap_condition_tail
  public static boolean trappl_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "trappl_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", TRAPPL)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, TRAPPL_INSTRUCTION, "<instruction>");
    r = consumeToken(b, TRAPPL);
    p = r; // pin = 1
    r = r && trap_condition_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // TRAPT trap_condition_tail
  public static boolean trapt_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "trapt_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", TRAPT)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, TRAPT_INSTRUCTION, "<instruction>");
    r = consumeToken(b, TRAPT);
    p = r; // pin = 1
    r = r && trap_condition_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // TRAPV
  public static boolean trapv_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "trapv_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", TRAPV)) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, TRAPV_INSTRUCTION, "<instruction>");
    r = consumeToken(b, TRAPV);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  /* ********************************************************** */
  // TRAPVC trap_condition_tail
  public static boolean trapvc_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "trapvc_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", TRAPVC)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, TRAPVC_INSTRUCTION, "<instruction>");
    r = consumeToken(b, TRAPVC);
    p = r; // pin = 1
    r = r && trap_condition_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // TRAPVS trap_condition_tail
  public static boolean trapvs_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "trapvs_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", TRAPVS)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, TRAPVS_INSTRUCTION, "<instruction>");
    r = consumeToken(b, TRAPVS);
    p = r; // pin = 1
    r = r && trap_condition_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // TST (tst_tail_data | tail_data_size_all___alterable_data | tst_tail_ard)
  public static boolean tst_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "tst_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", TST)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, TST_INSTRUCTION, "<instruction>");
    r = consumeToken(b, TST);
    p = r; // pin = 1
    r = r && tst_instruction_1(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  // tst_tail_data | tail_data_size_all___alterable_data | tst_tail_ard
  private static boolean tst_instruction_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "tst_instruction_1")) return false;
    boolean r;
    r = tst_tail_data(b, l + 1);
    if (!r) r = tail_data_size_all___alterable_data(b, l + 1);
    if (!r) r = tst_tail_ard(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // data_size_word_long? adm_ard
  static boolean tst_tail_ard(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "tst_tail_ard")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = tst_tail_ard_0(b, l + 1);
    r = r && adm_ard(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // data_size_word_long?
  private static boolean tst_tail_ard_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "tst_tail_ard_0")) return false;
    data_size_word_long(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // data_size_all? operand_data
  static boolean tst_tail_data(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "tst_tail_data")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = tst_tail_data_0(b, l + 1);
    r = r && operand_data(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // data_size_all?
  private static boolean tst_tail_data_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "tst_tail_data_0")) return false;
    data_size_all(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // UNLK adm_ard
  public static boolean unlk_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "unlk_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", UNLK)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, UNLK_INSTRUCTION, "<instruction>");
    r = consumeToken(b, UNLK);
    p = r; // pin = 1
    r = r && adm_ard(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

  /* ********************************************************** */
  // UNPK pack_unpk_tail
  public static boolean unpk_instruction(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "unpk_instruction")) return false;
    if (!nextTokenIs(b, "<instruction>", UNPK)) return false;
    boolean r, p;
    Marker m = enter_section_(b, l, _NONE_, UNPK_INSTRUCTION, "<instruction>");
    r = consumeToken(b, UNPK);
    p = r; // pin = 1
    r = r && pack_unpk_tail(b, l + 1);
    exit_section_(b, l, m, r, p, null);
    return r || p;
  }

}
